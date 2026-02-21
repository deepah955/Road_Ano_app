package com.roadmonitor

import android.app.*
import android.content.*
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.os.Handler
import android.os.IBinder
import android.os.Looper
import android.os.PowerManager
import android.provider.Settings
import com.google.android.gms.location.*
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL
import kotlin.math.abs
import kotlin.math.sqrt

class SensorMonitoringService : Service(), SensorEventListener {
    
    // Sensor managers
    private lateinit var sensorManager: SensorManager
    private var accelerometer: Sensor? = null
    private var gyroscope: Sensor? = null
    private lateinit var fusedLocationClient: FusedLocationProviderClient
    private lateinit var wakeLock: PowerManager.WakeLock
    private val handler = Handler(Looper.getMainLooper())
    
    // Core monitoring variables
    private var zPeak = 0.0
    private var lastSpikeTime = 0L
    private var lastEventTime = 0L
    private var isOrientationStable = true
    private var isUserInteracting = false
    private var currentSpeed = 0f
    private var lastLocation: android.location.Location? = null
    
    // Constants
    private val COOLDOWN = 10_000L // 10 seconds
    private val INTERACTION_PAUSE = 5_000L // 5 seconds
    private val Z_THRESHOLD = 3.5 // m/s²
    private val SPIKE_DURATION = 200L // ms
    private val MIN_SPEED = 15f // km/h
    private val GYRO_THRESHOLD = 1.5f
    private val STABILITY_DELAY = 2000L
    
    private lateinit var screenReceiver: BroadcastReceiver
    
    override fun onCreate() {
        super.onCreate()
        
        // Initialize sensors
        sensorManager = getSystemService(Context.SENSOR_SERVICE) as SensorManager
        accelerometer = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)
        gyroscope = sensorManager.getDefaultSensor(Sensor.TYPE_GYROSCOPE)
        
        // Initialize location
        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this)
        
        // Acquire wake lock
        val powerManager = getSystemService(Context.POWER_SERVICE) as PowerManager
        wakeLock = powerManager.newWakeLock(PowerManager.PARTIAL_WAKE_LOCK, "RoadMonitor::SensorLock")
        wakeLock.acquire()
        
        // Setup human interaction filter
        setupHumanInteractionFilter()
        
        // Start foreground service
        startForeground(1, createNotification())
        
        // Start monitoring
        startSensorMonitoring()
        startLocationUpdates()
    }
    
    private fun createNotification(): Notification {
        val channel = NotificationChannel(
            "road_monitor",
            "Road Monitoring",
            NotificationManager.IMPORTANCE_LOW
        )
        val notificationManager = getSystemService(NotificationManager::class.java)
        notificationManager.createNotificationChannel(channel)
        
        return Notification.Builder(this, "road_monitor")
            .setContentTitle("Road Monitor Active")
            .setContentText("Monitoring road conditions")
            .setSmallIcon(android.R.drawable.ic_menu_compass)
            .build()
    }
    
    private fun setupHumanInteractionFilter() {
        screenReceiver = object : BroadcastReceiver() {
            override fun onReceive(context: Context?, intent: Intent?) {
                when (intent?.action) {
                    Intent.ACTION_SCREEN_ON,
                    Intent.ACTION_USER_PRESENT -> {
                        isUserInteracting = true
                        handler.postDelayed({
                            isUserInteracting = false
                        }, INTERACTION_PAUSE)
                    }
                }
            }
        }
        
        val filter = IntentFilter().apply {
            addAction(Intent.ACTION_SCREEN_ON)
            addAction(Intent.ACTION_USER_PRESENT)
        }
        registerReceiver(screenReceiver, filter)
    }
    
    private fun startSensorMonitoring() {
        accelerometer?.let {
            sensorManager.registerListener(this, it, SensorManager.SENSOR_DELAY_GAME)
        }
        gyroscope?.let {
            sensorManager.registerListener(this, it, SensorManager.SENSOR_DELAY_GAME)
        }
    }
    
    private fun startLocationUpdates() {
        val locationRequest = LocationRequest.Builder(Priority.PRIORITY_HIGH_ACCURACY, 1000)
            .setMinUpdateIntervalMillis(500)
            .build()
        
        try {
            fusedLocationClient.requestLocationUpdates(
                locationRequest,
                object : LocationCallback() {
                    override fun onLocationResult(result: LocationResult) {
                        lastLocation = result.lastLocation
                        // Convert m/s to km/h
                        currentSpeed = (lastLocation?.speed ?: 0f) * 3.6f
                    }
                },
                null
            )
        } catch (e: SecurityException) {
            e.printStackTrace()
        }
    }
    
    override fun onSensorChanged(event: SensorEvent?) {
        event ?: return
        
        when (event.sensor.type) {
            Sensor.TYPE_ACCELEROMETER -> {
                // Monitor Z axis
                val z = abs(event.values[2].toDouble())
                if (z > zPeak) {
                    zPeak = z
                }
                
                // Detect spike >= 3.5 m/s²
                if (zPeak >= Z_THRESHOLD) {
                    val now = System.currentTimeMillis()
                    // Check spike duration < 200 ms
                    if (now - lastSpikeTime < SPIKE_DURATION) {
                        evaluateEvent()
                    }
                    lastSpikeTime = now
                }
            }
            
            Sensor.TYPE_GYROSCOPE -> {
                // Detect significant rotation
                val rotationMagnitude = sqrt(
                    event.values[0] * event.values[0] +
                    event.values[1] * event.values[1] +
                    event.values[2] * event.values[2]
                )
                
                if (rotationMagnitude > GYRO_THRESHOLD) {
                    isOrientationStable = false
                    handler.postDelayed({
                        isOrientationStable = true
                    }, STABILITY_DELAY)
                }
            }
        }
    }
    
    private fun evaluateEvent() {
        val now = System.currentTimeMillis()
        
        // 10 sec cooldown
        if (now - lastEventTime < COOLDOWN) return
        
        // Orientation stability required
        if (!isOrientationStable) return
        
        // Human interaction filter
        if (isUserInteracting) return
        
        // Speed > 15 km/h
        if (currentSpeed < MIN_SPEED) return
        
        // Z-axis threshold
        if (zPeak < Z_THRESHOLD) return
        
        // Classify event
        val predicted = classifyEvent(zPeak)
        
        lastEventTime = now
        showValidationDialog(predicted)
        
        // Reset peak
        zPeak = 0.0
    }
    
    private fun classifyEvent(z: Double): String {
        return when {
            z > 6.0 -> "SEVERE_ANOMALY"
            z in 3.5..6.0 -> "POTHOLE"
            else -> "ROAD_ANOMALY"
        }
    }
    
    private fun showValidationDialog(predictedType: String) {
        val location = lastLocation ?: return
        
        val intent = Intent(this, ValidationDialogActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK
            putExtra("predicted_type", predictedType)
            putExtra("z_peak", zPeak)
            putExtra("latitude", location.latitude)
            putExtra("longitude", location.longitude)
            putExtra("timestamp", System.currentTimeMillis())
        }
        startActivity(intent)
    }
    
    override fun onTaskRemoved(rootIntent: Intent?) {
        super.onTaskRemoved(rootIntent)
        isUserInteracting = true
        handler.postDelayed({
            isUserInteracting = false
        }, INTERACTION_PAUSE)
    }
    
    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}
    
    override fun onDestroy() {
        super.onDestroy()
        sensorManager.unregisterListener(this)
        unregisterReceiver(screenReceiver)
        if (wakeLock.isHeld) wakeLock.release()
    }
    
    override fun onBind(intent: Intent?): IBinder? = null
}
