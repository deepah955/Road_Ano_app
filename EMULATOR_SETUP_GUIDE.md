# 🚀 How to Run Road Monitor App on Emulator

## Prerequisites
1. Android Studio installed
2. Android SDK (API 26+)
3. Java 17 installed ✅ (Already detected on your system)

---

## Step 1: Update Configuration Files

### 1.1 Update `local.properties`
Open `local.properties` and set your Android SDK path:
```properties
sdk.dir=C\:\\Users\\YOUR_USERNAME\\AppData\\Local\\Android\\Sdk
```

Replace `YOUR_USERNAME` with your actual Windows username.

To find your SDK path:
- Open Android Studio
- File → Settings → Appearance & Behavior → System Settings → Android SDK
- Copy the "Android SDK Location" path

### 1.2 Update API Endpoint (Optional)
If you have a backend API ready:
- Open `app/src/main/java/com/roadmonitor/ValidationDialogActivity.kt`
- Line 88: Replace `https://YOUR_API_PLACEHOLDER/api/event` with your actual API URL

---

## Step 2: Open Project in Android Studio

1. Launch Android Studio
2. Click "Open an Existing Project"
3. Navigate to: `C:\Users\deepa\OneDrive\Desktop\Laptop backup\RoadAnomaly_App`
4. Click "OK"
5. Wait for Gradle sync to complete (this may take 2-5 minutes)

---

## Step 3: Create Android Virtual Device (AVD)

### 3.1 Open AVD Manager
- In Android Studio, click the "Device Manager" icon (phone icon) in the toolbar
- OR: Tools → Device Manager

### 3.2 Create New Virtual Device
1. Click "Create Device"
2. Select a device definition (recommended: Pixel 5)
3. Click "Next"

### 3.3 Select System Image
1. Select "Tiramisu" (API 33) or "UpsideDownCake" (API 34)
2. If not downloaded, click "Download" next to the system image
3. Click "Next"

### 3.4 Configure AVD
1. Name: "Road_Monitor_Test"
2. Click "Show Advanced Settings"
3. Enable these settings:
   - **Enable Device Frame**: Yes
   - **Boot option**: Cold boot
   - **Graphics**: Hardware - GLES 2.0
4. Click "Finish"

---

## Step 4: Configure Emulator for Sensor Testing

### 4.1 Start the Emulator
1. In Device Manager, click the ▶️ (Play) button next to your AVD
2. Wait for emulator to fully boot (1-2 minutes)

### 4.2 Enable Location Services
1. In emulator, open Settings
2. Go to Location
3. Turn ON "Use location"
4. Set location mode to "High accuracy"

### 4.3 Set Mock Location (Important!)
1. In emulator Settings → About emulated device
2. Tap "Build number" 7 times to enable Developer Options
3. Go back → System → Developer options
4. Enable "Mock location app" → Select "Road Monitor"

---

## Step 5: Run the App

### 5.1 Build and Install
1. In Android Studio, select your emulator from the device dropdown
2. Click the green ▶️ "Run" button
3. Wait for build to complete
4. App will install and launch automatically

### 5.2 Grant Permissions
When app launches, you'll see permission requests:
1. **Location Permission**: Click "Allow"
2. **Notification Permission**: Click "Allow"
3. **Display over other apps**: Click "Allow"

The app will then start the background service and close the main activity.

---

## Step 6: Test the App

### 6.1 Verify Service is Running
1. In emulator, swipe down from top to see notifications
2. You should see: "Road Monitor Active - Monitoring road conditions"

### 6.2 Simulate Road Anomaly

#### Method 1: Using Extended Controls
1. Click the "..." (More) button in emulator toolbar
2. Go to "Virtual sensors"
3. Select "Accelerometer"
4. Manually adjust Z-axis values:
   - Set Z to 15 or higher
   - Click "Apply"
   - Wait 200ms
   - Set Z back to 9.8
5. A validation dialog should appear!

#### Method 2: Using ADB Commands
Open terminal and run:
```bash
# Simulate pothole (Z-axis spike)
adb shell "input keyevent 82"
adb shell "am broadcast -a android.intent.action.SENSOR_TEST --es z_value 15.0"
```

### 6.3 Set GPS Location
1. In Extended Controls → Location
2. Enter coordinates:
   - Latitude: 12.9716
   - Longitude: 77.5946
3. Click "Send"
4. This simulates movement

### 6.4 Simulate Speed
Since emulator doesn't naturally simulate speed, you can:
1. Use Extended Controls → Location
2. Load a GPX/KML route file with speed data
3. OR modify the code temporarily to lower MIN_SPEED for testing

---

## Step 7: Testing Validation Dialog

When an event is detected:
1. A dialog will appear: "Confirm Road Event"
2. Shows detected type (e.g., "POTHOLE")
3. You have 6 seconds to select:
   - POTHOLE
   - SPEED_BREAKER
   - CONGESTION
   - ACCIDENT
   - IGNORE
4. If you don't select, it auto-confirms the predicted type
5. Event is sent to API (check Logcat for confirmation)

---

## Step 8: Monitor Logs

### 8.1 View Logcat
1. In Android Studio, click "Logcat" tab at bottom
2. Filter by "RoadMonitor" or "SensorMonitoring"
3. You'll see:
   - Service started
   - Sensor registrations
   - Location updates
   - Event detections
   - API calls

### 8.2 Useful Log Filters
```
tag:RoadMonitor
tag:SensorMonitoring
package:com.roadmonitor
```

---

## Troubleshooting

### Issue: Gradle Sync Failed
**Solution**: 
- Check internet connection
- File → Invalidate Caches → Invalidate and Restart
- Update Gradle: File → Project Structure → Project → Gradle Version

### Issue: Emulator Won't Start
**Solution**:
- Enable Virtualization in BIOS (VT-x/AMD-V)
- Tools → SDK Manager → SDK Tools → Install "Intel x86 Emulator Accelerator (HAXM)"

### Issue: Permissions Not Requested
**Solution**:
- Uninstall app from emulator
- Settings → Apps → Road Monitor → Uninstall
- Run app again

### Issue: Dialog Doesn't Show
**Solution**:
- Check "Display over other apps" permission is granted
- Settings → Apps → Road Monitor → Display over other apps → Allow

### Issue: No Location Updates
**Solution**:
- Enable location in emulator settings
- Send location via Extended Controls
- Check location permission is granted

### Issue: Sensors Not Working
**Solution**:
- Emulator sensors are limited
- Use Extended Controls → Virtual Sensors to manually trigger
- For real testing, use a physical device

---

## Testing on Physical Device (Recommended)

For accurate sensor testing:

1. Enable USB Debugging on your phone:
   - Settings → About Phone → Tap Build Number 7 times
   - Settings → Developer Options → Enable USB Debugging

2. Connect phone via USB

3. In Android Studio, select your phone from device dropdown

4. Click Run

5. Drive on actual roads to test real anomaly detection!

---

## Expected Behavior

✅ **Service starts automatically** on app launch
✅ **No UI** except validation dialog
✅ **Continuous monitoring** in background
✅ **10-second cooldown** between events
✅ **5-second pause** after screen interaction
✅ **Speed filter**: Only detects when moving > 15 km/h
✅ **Orientation filter**: Ignores phone handling
✅ **6-second dialog** timeout
✅ **API call** after validation

---

## Quick Command Reference

```bash
# Build APK
gradlew.bat assembleDebug

# Install on device/emulator
gradlew.bat installDebug

# View logs
adb logcat | findstr RoadMonitor

# Clear app data
adb shell pm clear com.roadmonitor

# Uninstall app
adb uninstall com.roadmonitor

# Check if service is running
adb shell dumpsys activity services | findstr SensorMonitoring
```

---

## Next Steps

1. ✅ Test on emulator with manual sensor input
2. ✅ Test on physical device while driving
3. ✅ Update API endpoint with your backend URL
4. ✅ Adjust thresholds based on real-world testing
5. ✅ Monitor battery usage and optimize if needed

---

## Support

If you encounter issues:
1. Check Logcat for error messages
2. Verify all permissions are granted
3. Ensure emulator has location enabled
4. Test on physical device for accurate results

Happy Testing! 🚗💨
