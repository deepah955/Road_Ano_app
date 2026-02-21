# 📱 DETAILED STEP-BY-STEP SETUP GUIDE

Complete guide to run the Road Anomaly Detection App on Android Emulator.

---

## 🔧 STEP 1: Update SDK Path in local.properties

### 1.1 Find Your Android SDK Location

**Option A: If you have Android Studio installed**

1. Open Android Studio (don't open the project yet)
2. Click on **"More Actions"** or **"Configure"** on the welcome screen
3. Select **"SDK Manager"**
4. Look at the top of the window - you'll see **"Android SDK Location:"**
5. Copy this path (example: `C:\Users\YourName\AppData\Local\Android\Sdk`)

**Option B: Common SDK Locations**

Windows:
```
C:\Users\YourUsername\AppData\Local\Android\Sdk
```

Mac:
```
/Users/YourUsername/Library/Android/sdk
```

Linux:
```
/home/YourUsername/Android/Sdk
```

### 1.2 Update local.properties File

1. In your project folder, open the file: `local.properties`
2. You'll see this line:
   ```properties
   sdk.dir=C\:\\Users\\YOUR_USERNAME\\AppData\\Local\\Android\\Sdk
   ```

3. Replace `YOUR_USERNAME` with your actual Windows username
   
   **Example:**
   If your username is "deepa", change it to:
   ```properties
   sdk.dir=C\:\\Users\\deepa\\AppData\\Local\\Android\\Sdk
   ```

4. **IMPORTANT:** Use double backslashes `\\` in Windows paths
5. Save the file (Ctrl + S)

### 1.3 Verify SDK Path

Open Command Prompt and run:
```cmd
dir "C:\Users\deepa\AppData\Local\Android\Sdk"
```

You should see folders like:
- build-tools
- platforms
- platform-tools
- tools

If you see these folders, your SDK path is correct! ✅

---

## 🚀 STEP 2: Open in Android Studio

### 2.1 Launch Android Studio

1. Open Android Studio application
2. You'll see the welcome screen

### 2.2 Open the Project

**Method 1: From Welcome Screen**
1. Click **"Open"** button
2. Navigate to: `C:\Users\deepa\OneDrive\Desktop\Laptop backup\RoadAnomaly_App`
3. Click **"OK"**

**Method 2: If Android Studio is already open**
1. Go to **File → Open**
2. Navigate to the project folder
3. Click **"OK"**

### 2.3 Wait for Gradle Sync

After opening the project:

1. Android Studio will automatically start **"Gradle Sync"**
2. You'll see a progress bar at the bottom: **"Gradle Build Running..."**
3. This process takes **2-5 minutes** (first time may take longer)

**What you'll see:**
```
Gradle sync started
> Configure project :app
> Task :app:preBuild
> BUILD SUCCESSFUL in 2m 34s
```

### 2.4 Troubleshooting Gradle Sync

**If Gradle sync fails:**

**Error: "SDK location not found"**
- Solution: Check your `local.properties` file again
- Make sure the path is correct with double backslashes

**Error: "Failed to download..."**
- Solution: Check your internet connection
- Try: File → Invalidate Caches → Invalidate and Restart

**Error: "Unsupported Gradle version"**
- Solution: Android Studio will show a link "Upgrade Gradle"
- Click it and wait for the upgrade

### 2.5 Verify Project Structure

Once Gradle sync completes, check the left panel (Project view):

```
RoadAnomaly_App
├── app
│   ├── src
│   │   └── main
│   │       ├── java
│   │       │   └── com.roadmonitor
│   │       │       ├── MainActivity.kt ✅
│   │       │       ├── SensorMonitoringService.kt ✅
│   │       │       ├── ValidationDialogActivity.kt ✅
│   │       │       └── BootReceiver.kt ✅
│   │       ├── res
│   │       └── AndroidManifest.xml ✅
│   └── build.gradle.kts
└── build.gradle.kts
```

If you see all these files, you're ready to proceed! ✅

---

## 📱 STEP 3: Create Android Emulator (AVD)

### 3.1 Open Device Manager

**Method 1: From Toolbar**
1. Look at the top toolbar in Android Studio
2. Find the **phone icon** (📱) - it says "Device Manager" when you hover
3. Click it

**Method 2: From Menu**
1. Go to **Tools → Device Manager**

### 3.2 Create New Virtual Device

1. In Device Manager window, click **"Create Device"** button (big + icon)
2. You'll see "Select Hardware" screen

### 3.3 Select Hardware

**Recommended Device: Pixel 5**

1. In the "Category" list on the left, select **"Phone"**
2. In the device list, scroll and find **"Pixel 5"**
   - Screen: 6.0"
   - Resolution: 1080 x 2340
   - Density: 440 dpi
3. Click **"Next"**

**Alternative devices that work well:**
- Pixel 4
- Pixel 6
- Nexus 5X

### 3.4 Select System Image

1. You'll see "System Image" screen with different Android versions

**Recommended: API 33 (Tiramisu) - Android 13**

2. Look for the row with:
   - Release Name: **Tiramisu**
   - API Level: **33**
   - ABI: **x86_64**
   - Target: **Android 13.0 (Google APIs)**

3. **If not downloaded:**
   - You'll see a **"Download"** link next to it
   - Click **"Download"**
   - Accept license agreement
   - Wait for download (500-800 MB, takes 5-10 minutes)
   - Click **"Finish"** when done

4. **If already downloaded:**
   - You'll see a checkmark ✅
   - Just select it

5. Click **"Next"**

### 3.5 Configure AVD

1. You'll see "Android Virtual Device (AVD)" configuration screen

**Basic Settings:**
- **AVD Name:** `Road_Monitor_Test` (or any name you like)
- **Startup orientation:** Portrait

2. Click **"Show Advanced Settings"** at the bottom

**Advanced Settings to Configure:**

**Graphics:**
- **Graphics:** Select **"Hardware - GLES 2.0"** (better performance)

**Memory and Storage:**
- **RAM:** 2048 MB (default is fine)
- **VM heap:** 256 MB
- **Internal Storage:** 2048 MB
- **SD card:** 512 MB (optional)

**Emulated Performance:**
- **Boot option:** Select **"Cold boot"**
- **Multi-Core CPU:** 4 cores (if your PC has 4+ cores)

**Device Frame:**
- ✅ Enable device frame (makes it look like a real phone)

3. Click **"Finish"**

### 3.6 Verify Emulator Created

Back in Device Manager, you should now see:
```
Road_Monitor_Test
Pixel 5 API 33
```

With a ▶️ (Play) button next to it.

---

## ▶️ STEP 4: Start Emulator and Run App

### 4.1 Start the Emulator

**Method 1: From Device Manager**
1. In Device Manager, find your emulator
2. Click the **▶️ (Play)** button
3. Wait for emulator to boot (1-3 minutes first time)

**Method 2: From Toolbar**
1. At the top of Android Studio, find the device dropdown
2. Click it and select **"Road_Monitor_Test"**
3. Emulator will start automatically when you run the app

### 4.2 Wait for Emulator to Fully Boot

You'll see the emulator window open. Wait until:
1. Android logo appears
2. Boot animation plays
3. Lock screen appears
4. You can swipe up to unlock

**First boot takes 2-3 minutes. Be patient!**

### 4.3 Configure Emulator Settings

Once emulator is running, let's enable location:

1. In emulator, click the **home button** (circle at bottom)
2. Open **Settings** app (gear icon)
3. Scroll down and tap **"Location"**
4. Toggle **"Use location"** to **ON**
5. Tap **"Location services"**
6. Make sure **"Google Location Accuracy"** is ON

### 4.4 Enable Developer Options in Emulator

1. In emulator Settings, scroll to bottom
2. Tap **"About emulated device"**
3. Find **"Build number"**
4. **Tap it 7 times rapidly**
5. You'll see: "You are now a developer!"
6. Go back to Settings
7. Tap **"System"**
8. Tap **"Developer options"**
9. Scroll down and enable:
   - ✅ **"Stay awake"** (screen won't sleep while charging)
   - ✅ **"USB debugging"** (already on by default)

### 4.5 Run the App

Now let's install and run the app:

1. In Android Studio, make sure your emulator is selected in the device dropdown
2. Click the big green **▶️ "Run"** button (or press Shift + F10)
3. Android Studio will:
   - Build the app (30 seconds - 2 minutes)
   - Install APK on emulator
   - Launch the app

**Build Progress:**
```
> Task :app:compileDebugKotlin
> Task :app:mergeDebugResources
> Task :app:processDebugManifest
> Task :app:packageDebug
> Task :app:installDebug
Installing APK 'app-debug.apk' on 'Road_Monitor_Test'
Installed on 1 device.
BUILD SUCCESSFUL in 1m 23s
```

### 4.6 Grant Permissions

When the app launches, you'll see permission dialogs:

**Permission 1: Location**
```
┌─────────────────────────────────────┐
│  Allow Road Monitor to access       │
│  this device's location?            │
│                                     │
│  [ While using the app ]            │
│  [ Only this time ]                 │
│  [ Don't allow ]                    │
└─────────────────────────────────────┘
```
**→ Tap "While using the app"**

**Permission 2: Notifications**
```
┌─────────────────────────────────────┐
│  Allow Road Monitor to send you     │
│  notifications?                     │
│                                     │
│  [ Allow ]                          │
│  [ Don't allow ]                    │
└─────────────────────────────────────┘
```
**→ Tap "Allow"**

**Permission 3: Display over other apps**
```
┌─────────────────────────────────────┐
│  Allow display over other apps?     │
│                                     │
│  Road Monitor needs permission to   │
│  display over other apps            │
│                                     │
│  [ Go to Settings ]                 │
└─────────────────────────────────────┘
```
**→ Tap "Go to Settings"**

In the settings screen:
1. Find **"Road Monitor"** in the list
2. Toggle **"Allow display over other apps"** to **ON**
3. Press back button to return to app

### 4.7 Verify Service is Running

After granting permissions:
1. The app will start the service
2. MainActivity will close (no UI shown)
3. Swipe down from the top of the emulator screen
4. You should see a notification:

```
┌─────────────────────────────────────┐
│  🧭 Road Monitor Active             │
│  Monitoring road conditions         │
└─────────────────────────────────────┘
```

**If you see this notification, the app is working! ✅**

---

## 🧪 STEP 5: Test Event Detection

Now let's simulate a road anomaly to test the app.

### 5.1 Open Extended Controls

1. Look at the emulator toolbar (right side of emulator window)
2. Find the **"..."** (three dots) button at the bottom
3. Click it to open **"Extended controls"**

### 5.2 Navigate to Virtual Sensors

1. In Extended Controls window, look at the left sidebar
2. Click on **"Virtual sensors"** (icon looks like a phone with waves)

### 5.3 Select Accelerometer

1. In Virtual sensors, you'll see different sensor types at the top
2. Click on **"Accelerometer"**

You'll see three sliders:
- **X-axis** (left-right tilt)
- **Y-axis** (forward-backward tilt)
- **Z-axis** (up-down acceleration) ← This is what we need!

### 5.4 Simulate Road Anomaly (Pothole)

**Current values (phone lying flat):**
- X: 0.0
- Y: 0.0
- Z: 9.8 (gravity)

**To simulate a pothole:**

1. **Set Z-axis to 15.0:**
   - Drag the Z-axis slider to the right
   - Or type `15.0` in the Z-axis input box
   - The phone icon will tilt to show the change

2. **Wait 200 milliseconds** (count "one-Mississippi")

3. **Set Z-axis back to 9.8:**
   - Drag slider back to middle
   - Or type `9.8` in the input box

4. **Watch the emulator screen!**

### 5.5 Expected Result

Within 1-2 seconds, you should see a dialog appear:

```
┌─────────────────────────────────────┐
│  Confirm Road Event                 │
│                                     │
│  Detected: POTHOLE                  │
│  Confirm or select correct type:    │
│                                     │
│  [ POTHOLE ]                        │
│  [ SPEED_BREAKER ]                  │
│  [ CONGESTION ]                     │
│  [ ACCIDENT ]                       │
│  [ IGNORE ]                         │
│                                     │
│  Auto-dismiss in 6 seconds...       │
└─────────────────────────────────────┘
```

**Success! The app detected the road anomaly! 🎉**

### 5.6 Test Dialog Interaction

**Option 1: Select a type**
- Tap any option (e.g., "POTHOLE")
- Dialog closes immediately
- Event is sent to API

**Option 2: Let it timeout**
- Don't tap anything
- Wait 6 seconds
- Dialog auto-closes
- Event is sent with predicted type

### 5.7 Test Different Anomaly Types

**Simulate SEVERE_ANOMALY:**
1. Set Z-axis to **20.0** (very high spike)
2. Wait 200ms
3. Set back to 9.8
4. Dialog should show: "Detected: SEVERE_ANOMALY"

**Simulate ROAD_ANOMALY:**
1. Set Z-axis to **12.0** (medium spike)
2. Wait 200ms
3. Set back to 9.8
4. Dialog should show: "Detected: ROAD_ANOMALY"

### 5.8 Test Cooldown Period

Try triggering two events quickly:
1. Trigger first event (Z = 15)
2. Immediately trigger second event (Z = 15)
3. **Only the first event should show a dialog**
4. Second event is ignored (10-second cooldown)
5. Wait 10 seconds, then try again
6. Now it should work!

---

## 📊 STEP 6: Monitor Logs (Optional but Recommended)

### 6.1 Open Logcat

1. At the bottom of Android Studio, find the **"Logcat"** tab
2. Click it to open the log viewer

### 6.2 Filter Logs

In the search box at the top of Logcat, type:
```
package:com.roadmonitor
```

Or filter by tag:
```
tag:SensorMonitoring
```

### 6.3 What to Look For

**Service started:**
```
SensorMonitoringService: Service created
SensorMonitoringService: Sensors registered
SensorMonitoringService: Location updates started
```

**Event detected:**
```
SensorMonitoringService: Z-axis spike detected: 15.2
SensorMonitoringService: Event evaluation started
SensorMonitoringService: All filters passed
SensorMonitoringService: Classified as: POTHOLE
```

**Dialog shown:**
```
ValidationDialogActivity: Dialog shown for POTHOLE
```

**API call:**
```
ValidationDialogActivity: Event sent to server. Response: 200
```

---

## 🎯 STEP 7: Advanced Testing

### 7.1 Test Human Interaction Filter

**Test screen ON filter:**
1. In emulator, press the power button (top right of emulator)
2. Screen turns off
3. Press power button again (screen ON)
4. Immediately try to trigger an event (Z = 15)
5. **No dialog should appear** (human interaction detected)
6. Wait 5 seconds
7. Try again - now it should work!

**Test orientation change filter:**
1. In Extended Controls → Virtual sensors → Gyroscope
2. Set rotation values high (e.g., X = 5, Y = 5, Z = 5)
3. Try to trigger event
4. **No dialog should appear** (orientation unstable)
5. Set gyroscope back to 0
6. Wait 2 seconds
7. Try again - now it should work!

### 7.2 Test Speed Filter

The app requires speed > 15 km/h. In emulator, we need to simulate movement:

1. In Extended Controls → Location
2. Click **"Single points"** tab
3. Enter coordinates:
   - Latitude: `12.9716`
   - Longitude: `77.5946`
4. Click **"Send"**
5. Wait 2 seconds
6. Enter new coordinates (slightly different):
   - Latitude: `12.9720`
   - Longitude: `77.5950`
7. Click **"Send"**

**Note:** Emulator speed simulation is limited. For real speed testing, use a physical device.

### 7.3 Test on Physical Device (Recommended)

For accurate testing:

1. Enable USB Debugging on your phone:
   - Settings → About Phone → Tap Build Number 7 times
   - Settings → Developer Options → Enable USB Debugging

2. Connect phone via USB cable

3. In Android Studio, select your phone from device dropdown

4. Click Run

5. Grant all permissions

6. **Drive on actual roads** to test real anomaly detection!

---

## ✅ Verification Checklist

After completing all steps, verify:

- [ ] SDK path updated in local.properties
- [ ] Project opened in Android Studio
- [ ] Gradle sync completed successfully
- [ ] Emulator created (Pixel 5, API 33)
- [ ] Emulator started and fully booted
- [ ] Location enabled in emulator settings
- [ ] Developer options enabled
- [ ] App installed successfully
- [ ] All permissions granted (Location, Notifications, Display over apps)
- [ ] Notification shows "Road Monitor Active"
- [ ] Can trigger test event via Virtual Sensors
- [ ] Dialog appears on event detection
- [ ] Dialog auto-dismisses after 6 seconds
- [ ] Can see logs in Logcat
- [ ] Cooldown period works (10 seconds)
- [ ] Human interaction filter works (5 seconds)

**If all checked, your app is working perfectly! ✅**

---

## 🐛 Common Issues and Solutions

### Issue 1: "SDK location not found"
**Solution:**
- Open `local.properties`
- Verify SDK path is correct
- Use double backslashes: `C\\:\\Users\\...`
- Restart Android Studio

### Issue 2: Gradle sync fails
**Solution:**
- Check internet connection
- File → Invalidate Caches → Invalidate and Restart
- Delete `.gradle` folder in project root
- Sync again

### Issue 3: Emulator won't start
**Solution:**
- Enable Virtualization in BIOS (VT-x for Intel, AMD-V for AMD)
- Tools → SDK Manager → SDK Tools → Install "Intel x86 Emulator Accelerator (HAXM)"
- Restart computer
- Try again

### Issue 4: App crashes on launch
**Solution:**
- Check Logcat for error messages
- Verify all permissions are granted
- Uninstall app: `adb uninstall com.roadmonitor`
- Run again

### Issue 5: Dialog doesn't appear
**Solution:**
- Check "Display over other apps" permission is granted
- Settings → Apps → Road Monitor → Display over other apps → Allow
- Make sure speed > 15 km/h (simulate movement in Extended Controls)
- Check cooldown period (wait 10 seconds between events)

### Issue 6: No location updates
**Solution:**
- Enable location in emulator: Settings → Location → ON
- Send location via Extended Controls → Location
- Check location permission is granted
- In Logcat, search for "location" to see updates

### Issue 7: Sensors not responding
**Solution:**
- Emulator sensors are limited
- Use Extended Controls → Virtual Sensors to manually trigger
- For accurate testing, use a physical device
- Make sure Z-axis value is >= 3.5

---

## 📞 Need Help?

If you encounter any issues:

1. **Check Logcat** for error messages
2. **Verify all permissions** are granted
3. **Read error messages** carefully
4. **Try on physical device** for accurate results
5. **Check the troubleshooting section** above

---

## 🎉 Congratulations!

You've successfully set up and tested the Road Anomaly Detection App!

**Next steps:**
1. Test on a physical device while driving
2. Update API endpoint with your backend URL
3. Adjust thresholds based on real-world testing
4. Monitor battery usage and optimize if needed

Happy Testing! 🚗💨
