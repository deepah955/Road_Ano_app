package com.roadmonitor

import android.app.Activity
import android.app.AlertDialog
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.provider.Settings
import android.view.WindowManager
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL

class ValidationDialogActivity : Activity() {
    
    private val AUTO_DISMISS_DELAY = 6000L // 6 seconds
    private val handler = Handler(Looper.getMainLooper())
    
    private var predictedType = ""
    private var zPeak = 0.0
    private var latitude = 0.0
    private var longitude = 0.0
    private var timestamp = 0L
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Get data from intent
        predictedType = intent.getStringExtra("predicted_type") ?: "ROAD_ANOMALY"
        zPeak = intent.getDoubleExtra("z_peak", 0.0)
        latitude = intent.getDoubleExtra("latitude", 0.0)
        longitude = intent.getDoubleExtra("longitude", 0.0)
        timestamp = intent.getLongExtra("timestamp", System.currentTimeMillis())
        
        showDialog()
    }
    
    private fun showDialog() {
        val builder = AlertDialog.Builder(this)
        builder.setTitle("Confirm Road Event")
        builder.setMessage("Detected: $predictedType\nConfirm or select correct type:")
        
        val types = arrayOf("POTHOLE", "SPEED_BREAKER", "CONGESTION", "ACCIDENT", "IGNORE")
        
        builder.setItems(types) { dialog, which ->
            val selected = when(which) {
                0 -> "POTHOLE"
                1 -> "SPEED_BREAKER"
                2 -> "CONGESTION"
                3 -> "ACCIDENT"
                else -> null // IGNORE
            }
            handler.removeCallbacksAndMessages(null)
            sendEventToServer(predictedType, selected)
            finish()
        }
        
        builder.setOnCancelListener {
            handler.removeCallbacksAndMessages(null)
            sendEventToServer(predictedType, null)
            finish()
        }
        
        val dialog = builder.create()
        
        // Allow dialog to show over other apps
        dialog.window?.setType(WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY)
        dialog.show()
        
        // Auto-dismiss after 6 seconds with predicted type
        handler.postDelayed({
            if (dialog.isShowing) {
                dialog.dismiss()
                sendEventToServer(predictedType, null)
                finish()
            }
        }, AUTO_DISMISS_DELAY)
    }
    
    private fun sendEventToServer(predicted: String, validated: String?) {
        val payload = JSONObject().apply {
            put("device_id", Settings.Secure.getString(contentResolver, Settings.Secure.ANDROID_ID))
            put("latitude", latitude)
            put("longitude", longitude)
            put("z_peak", zPeak)
            put("predicted_type", predicted)
            put("validated_type", validated)
            put("timestamp", timestamp)
        }
        
        Thread {
            try {
                val url = URL("https://YOUR_API_PLACEHOLDER/api/event")
                val conn = url.openConnection() as HttpURLConnection
                conn.requestMethod = "POST"
                conn.doOutput = true
                conn.setRequestProperty("Content-Type", "application/json")
                conn.outputStream.write(payload.toString().toByteArray())
                val responseCode = conn.responseCode
                conn.disconnect()
                println("Event sent to server. Response: $responseCode")
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }.start()
    }
    
    override fun onDestroy() {
        super.onDestroy()
        handler.removeCallbacksAndMessages(null)
    }
}
