# 📸 VISUAL GUIDE - What You'll See at Each Step

This guide shows you exactly what to expect on your screen at each step.

---

## 🖥️ STEP 1: Android Studio Welcome Screen

**What you'll see when you open Android Studio:**

```
┌────────────────────────────────────────────────────────────┐
│  Android Studio                                      _ □ ✕ │
├────────────────────────────────────────────────────────────┤
│                                                            │
│              🤖 Android Studio                             │
│                                                            │
│         ┌──────────────────────────────────┐              │
│         │  New Project                     │              │
│         └──────────────────────────────────┘              │
│                                                            │
│         ┌──────────────────────────────────┐              │
│         │  Open                            │  ← Click this│
│         └──────────────────────────────────┘              │
│                                                            │
│         ┌──────────────────────────────────┐              │
│         │  Get from VCS                    │              │
│         └──────────────────────────────────┘              │
│                                                            │
│  Recent Projects:                                          │
│  (empty or shows previous projects)                        │
│                                                            │
└────────────────────────────────────────────────────────────┘
```

---

## 📁 STEP 2: File Browser - Select Project

**What you'll see when browsing for the project:**

```
┌────────────────────────────────────────────────────────────┐
│  Open File or Project                              _ □ ✕   │
├────────────────────────────────────────────────────────────┤
│  Look in: Desktop > Laptop backup                          │
│  ┌────────────────────────────────────────────────────┐    │
│  │  📁 Documents                                      │    │
│  │  📁 Downloads                                      │    │
│  │  📁 Pictures                                       │    │
│  │  📁 RoadAnomaly_App  ← Select this folder         │    │
│  │  📁 Other folders                                  │    │
│  └────────────────────────────────────────────────────┘    │
│                                                            │
│  File name: RoadAnomaly_App                                │
│                                                            │
│  [Cancel]                                    [OK] ← Click  │
└────────────────────────────────────────────────────────────┘
```

---

## ⚙️ STEP 3: Gradle Sync in Progress

**What you'll see at the bottom of Android Studio:**

```
┌────────────────────────────────────────────────────────────┐
│  🔄 Gradle Build Running...                                │
│  ████████████████░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░  45%    │
│                                                            │
│  > Configure project :app                                  │
│  > Task :app:preBuild                                      │
│  > Task :app:compileDebugKotlin                            │
│                                                            │
│  This may take 2-5 minutes on first run...                 │
└────────────────────────────────────────────────────────────┘
```

**When complete:**

```
┌────────────────────────────────────────────────────────────┐
│  ✅ BUILD SUCCESSFUL in 2m 34s                             │
│  47 actionable tasks: 47 executed                          │
└────────────────────────────────────────────────────────────┘
```

---

## 📱 STEP 4: Device Manager

**What you'll see when you open Device Manager:**

```
┌────────────────────────────────────────────────────────────┐
│  Device Manager                                      _ □ ✕ │
├────────────────────────────────────────────────────────────┤
│  Virtual  │  Physical                                      │
│  ─────────┴──────────────────────────────────────────      │
│                                                            │
│  No devices                                                │
│                                                            │
│         ┌──────────────────────────────────┐              │
│         │  ➕ Create Device                │  ← Click     │
│         └──────────────────────────────────┘              │
│                                                            │
└────────────────────────────────────────────────────────────┘
```

---

## 📱 STEP 5: Select Hardware

**What you'll see in hardware selection:**

```
┌────────────────────────────────────────────────────────────┐
│  Select Hardware                                     _ □ ✕ │
├────────────────────────────────────────────────────────────┤
│  Category:        Device:                                  │
│  ┌──────────┐    ┌────────────────────────────────────┐   │
│  │ Phone    │    │ Name         Size    Resolution    │   │
│  │ Tablet   │    │ ──────────────────────────────────│   │
│  │ Wear OS  │    │ Pixel 2      5.0"   1080 x 1920   │   │
│  │ TV       │    │ Pixel 3      5.5"   1080 x 2160   │   │
│  │ Auto     │    │ Pixel 4      5.7"   1080 x 2280   │   │
│  └──────────┘    │ Pixel 5 ✓    6.0"   1080 x 2340   │   │
│                  │ Pixel 6      6.4"   1080 x 2400   │   │
│                  └────────────────────────────────────┘   │
│                                                            │
│  [Cancel]                    [Previous]  [Next] ← Click   │
└────────────────────────────────────────────────────────────┘
```

---

## 💿 STEP 6: System Image Selection

**What you'll see in system image screen:**

```
┌────────────────────────────────────────────────────────────┐
│  System Image                                        _ □ ✕ │
├────────────────────────────────────────────────────────────┤
│  Recommended  │  x86 Images  │  Other Images               │
│  ─────────────┴──────────────┴─────────────────────        │
│                                                            │
│  Release Name    API Level  ABI      Target               │
│  ──────────────────────────────────────────────────────    │
│  UpsideDownCake  34         x86_64   Android 14.0         │
│  Tiramisu ✓      33         x86_64   Android 13.0         │
│  S               32         x86_64   Android 12.0         │
│  R               30         x86_64   Android 11.0         │
│                                                            │
│  ⚠️ If "Download" link appears, click it first             │
│                                                            │
│  [Cancel]                    [Previous]  [Next] ← Click   │
└────────────────────────────────────────────────────────────┘
```

---

## ⚙️ STEP 7: AVD Configuration

**What you'll see in AVD config screen:**

```
┌────────────────────────────────────────────────────────────┐
│  Android Virtual Device (AVD)                        _ □ ✕ │
├────────────────────────────────────────────────────────────┤
│  AVD Name: Road_Monitor_Test                               │
│                                                            │
│  Pixel 5 API 33                                            │
│  ┌────────────────────────────────────────────────────┐   │
│  │  [Phone preview image]                             │   │
│  │                                                    │   │
│  │  6.0" 1080x2340 440dpi                             │   │
│  └────────────────────────────────────────────────────┘   │
│                                                            │
│  Startup orientation: ⚪ Portrait  ⚪ Landscape             │
│                                                            │
│  ▼ Show Advanced Settings  ← Click to expand              │
│                                                            │
│  [Cancel]                    [Previous]  [Finish] ← Click │
└────────────────────────────────────────────────────────────┘
```

**Advanced Settings (expanded):**

```
│  Graphics:                                                 │
│  ┌────────────────────────────────────────────────────┐   │
│  │ Hardware - GLES 2.0  ▼                             │   │
│  └────────────────────────────────────────────────────┘   │
│                                                            │
│  Memory and Storage:                                       │
│  RAM:              2048 MB                                 │
│  VM heap:          256 MB                                  │
│  Internal Storage: 2048 MB                                 │
│                                                            │
│  Boot option:                                              │
│  ⚪ Quick boot  ⚫ Cold boot                                │
│                                                            │
│  Emulated Performance:                                     │
│  Multi-Core CPU: 4 cores                                   │
│                                                            │
│  ☑ Enable device frame                                     │
```

---

## 🚀 STEP 8: Emulator Starting

**What you'll see when emulator starts:**

```
┌────────────────────────────────────────────────────────────┐
│  Road_Monitor_Test                               🔊 ⚙️ ✕   │
├────────────────────────────────────────────────────────────┤
│  ┌────────────────────────────────────────────────────┐   │
│  │                                                    │   │
│  │                                                    │   │
│  │                                                    │   │
│  │                  🤖                                │   │
│  │                                                    │   │
│  │              Android                               │   │
│  │                                                    │   │
│  │          [Boot animation]                          │   │
│  │                                                    │   │
│  │                                                    │   │
│  │                                                    │   │
│  └────────────────────────────────────────────────────┘   │
│                                                            │
│  [◀] [⚫] [▢]  ← Navigation buttons                        │
└────────────────────────────────────────────────────────────┘
```

**After boot (lock screen):**

```
│  ┌────────────────────────────────────────────────────┐   │
│  │                                                    │   │
│  │                  12:30                             │   │
│  │              Monday, Feb 21                        │   │
│  │                                                    │   │
│  │                                                    │   │
│  │                  🔒                                │   │
│  │                                                    │   │
│  │            Swipe up to unlock                      │   │
│  │                                                    │   │
│  │                                                    │   │
│  └────────────────────────────────────────────────────┘   │
```

---

## ▶️ STEP 9: Running the App

**What you'll see in Android Studio when building:**

```
┌────────────────────────────────────────────────────────────┐
│  Build Output                                              │
├────────────────────────────────────────────────────────────┤
│  > Task :app:preBuild                                      │
│  > Task :app:compileDebugKotlin                            │
│  > Task :app:mergeDebugResources                           │
│  > Task :app:processDebugManifest                          │
│  > Task :app:packageDebug                                  │
│  > Task :app:installDebug                                  │
│                                                            │
│  Installing APK 'app-debug.apk' on 'Road_Monitor_Test'     │
│  Installed on 1 device.                                    │
│                                                            │
│  ✅ BUILD SUCCESSFUL in 1m 23s                             │
│  42 actionable tasks: 42 executed                          │
└────────────────────────────────────────────────────────────┘
```

---

## 🔐 STEP 10: Permission Dialogs

**Permission 1: Location**

```
┌────────────────────────────────────────────────────────────┐
│  Road_Monitor_Test                               🔊 ⚙️ ✕   │
├────────────────────────────────────────────────────────────┤
│  ┌────────────────────────────────────────────────────┐   │
│  │                                                    │   │
│  │  ┌──────────────────────────────────────────┐     │   │
│  │  │                                          │     │   │
│  │  │  Allow Road Monitor to access this      │     │   │
│  │  │  device's location?                     │     │   │
│  │  │                                          │     │   │
│  │  │  ┌────────────────────────────────────┐ │     │   │
│  │  │  │ While using the app            ✓   │ │     │   │
│  │  │  └────────────────────────────────────┘ │     │   │
│  │  │                                          │     │   │
│  │  │  ┌────────────────────────────────────┐ │     │   │
│  │  │  │ Only this time                     │ │     │   │
│  │  │  └────────────────────────────────────┘ │     │   │
│  │  │                                          │     │   │
│  │  │  ┌────────────────────────────────────┐ │     │   │
│  │  │  │ Don't allow                        │ │     │   │
│  │  │  └────────────────────────────────────┘ │     │   │
│  │  │                                          │     │   │
│  │  └──────────────────────────────────────────┘     │   │
│  │                                                    │   │
│  └────────────────────────────────────────────────────┘   │
└────────────────────────────────────────────────────────────┘
```

**Permission 2: Notifications**

```
│  │  ┌──────────────────────────────────────────┐     │   │
│  │  │                                          │     │   │
│  │  │  Allow Road Monitor to send you         │     │   │
│  │  │  notifications?                         │     │   │
│  │  │                                          │     │   │
│  │  │  ┌────────────────────────────────────┐ │     │   │
│  │  │  │ Allow                          ✓   │ │     │   │
│  │  │  └────────────────────────────────────┘ │     │   │
│  │  │                                          │     │   │
│  │  │  ┌────────────────────────────────────┐ │     │   │
│  │  │  │ Don't allow                        │ │     │   │
│  │  │  └────────────────────────────────────┘ │     │   │
│  │  │                                          │     │   │
│  │  └──────────────────────────────────────────┘     │   │
```

---

## 🔔 STEP 11: Service Running Notification

**What you'll see when you swipe down from top:**

```
┌────────────────────────────────────────────────────────────┐
│  Road_Monitor_Test                               🔊 ⚙️ ✕   │
├────────────────────────────────────────────────────────────┤
│  ┌────────────────────────────────────────────────────┐   │
│  │  Notifications                                     │   │
│  │  ────────────────────────────────────────────      │   │
│  │                                                    │   │
│  │  ┌──────────────────────────────────────────┐     │   │
│  │  │ 🧭 Road Monitor Active                   │     │   │
│  │  │ Monitoring road conditions               │     │   │
│  │  │                                          │     │   │
│  │  │ Ongoing                                  │     │   │
│  │  └──────────────────────────────────────────┘     │   │
│  │                                                    │   │
│  │  No other notifications                            │   │
│  │                                                    │   │
│  └────────────────────────────────────────────────────┘   │
└────────────────────────────────────────────────────────────┘
```

---

## 🎛️ STEP 12: Extended Controls

**What you'll see when you click "..." on emulator:**

```
┌────────────────────────────────────────────────────────────┐
│  Extended controls                               _ □ ✕     │
├────────────────────────────────────────────────────────────┤
│  ┌──────────┐  ┌────────────────────────────────────┐     │
│  │ 📍 Loc   │  │  Location                          │     │
│  │ 📱 Cell  │  │                                    │     │
│  │ 🔋 Batt  │  │  Single points  │  Routes          │     │
│  │ 📞 Phone │  │  ──────────────┴──────────────     │     │
│  │ 📂 Dir   │  │                                    │     │
│  │ 🎮 Virt  │◄─Click this                           │     │
│  │ 🔧 Sett  │  │  Latitude:  12.9716                │     │
│  │ 📷 Cam   │  │  Longitude: 77.5946                │     │
│  │ 🐛 Bug   │  │                                    │     │
│  └──────────┘  │  [Send]                            │     │
│                └────────────────────────────────────┘     │
└────────────────────────────────────────────────────────────┘
```

**When you click "Virtual sensors":**

```
│  ┌──────────┐  ┌────────────────────────────────────┐     │
│  │ 📍 Loc   │  │  Virtual sensors                   │     │
│  │ 📱 Cell  │  │                                    │     │
│  │ 🔋 Batt  │  │  Accelerometer │ Gyroscope │ ...  │     │
│  │ 📞 Phone │  │  ──────────────┴───────────┴───    │     │
│  │ 📂 Dir   │  │                                    │     │
│  │ 🎮 Virt  │◄─Selected                             │     │
│  │ 🔧 Sett  │  │  X-axis: ━━━━━●━━━━━  0.0         │     │
│  │ 📷 Cam   │  │  Y-axis: ━━━━━●━━━━━  0.0         │     │
│  │ 🐛 Bug   │  │  Z-axis: ━━━━━━━━━●━  9.8         │     │
│  └──────────┘  │                                    │     │
│                │  [Phone icon showing orientation]  │     │
│                └────────────────────────────────────┘     │
```

---

## 🎯 STEP 13: Simulating Event

**Set Z-axis to 15:**

```
│                │  X-axis: ━━━━━●━━━━━  0.0         │     │
│                │  Y-axis: ━━━━━●━━━━━  0.0         │     │
│                │  Z-axis: ━━━━━━━━━━━●  15.0 ← Set │     │
│                │                                    │     │
│                │  [Phone icon tilted]               │     │
```

**Wait 200ms, then set back to 9.8:**

```
│                │  Z-axis: ━━━━━━━━━●━  9.8 ← Reset │     │
```

---

## 🎉 STEP 14: Validation Dialog Appears!

**What you'll see on the emulator screen:**

```
┌────────────────────────────────────────────────────────────┐
│  Road_Monitor_Test                               🔊 ⚙️ ✕   │
├────────────────────────────────────────────────────────────┤
│  ┌────────────────────────────────────────────────────┐   │
│  │                                                    │   │
│  │  ┌──────────────────────────────────────────┐     │   │
│  │  │  Confirm Road Event                      │     │   │
│  │  │  ──────────────────────────────────────  │     │   │
│  │  │                                          │     │   │
│  │  │  Detected: POTHOLE                       │     │   │
│  │  │  Confirm or select correct type:         │     │   │
│  │  │                                          │     │   │
│  │  │  ┌────────────────────────────────────┐ │     │   │
│  │  │  │ POTHOLE                            │ │     │   │
│  │  │  └────────────────────────────────────┘ │     │   │
│  │  │  ┌────────────────────────────────────┐ │     │   │
│  │  │  │ SPEED_BREAKER                      │ │     │   │
│  │  │  └────────────────────────────────────┘ │     │   │
│  │  │  ┌────────────────────────────────────┐ │     │   │
│  │  │  │ CONGESTION                         │ │     │   │
│  │  │  └────────────────────────────────────┘ │     │   │
│  │  │  ┌────────────────────────────────────┐ │     │   │
│  │  │  │ ACCIDENT                           │ │     │   │
│  │  │  └────────────────────────────────────┘ │     │   │
│  │  │  ┌────────────────────────────────────┐ │     │   │
│  │  │  │ IGNORE                             │ │     │   │
│  │  │  └────────────────────────────────────┘ │     │   │
│  │  │                                          │     │   │
│  │  └──────────────────────────────────────────┘     │   │
│  │                                                    │   │
│  └────────────────────────────────────────────────────┘   │
└────────────────────────────────────────────────────────────┘
```

**SUCCESS! 🎉 The app detected the road anomaly!**

---

## 📊 STEP 15: Logcat Output

**What you'll see in Logcat (bottom of Android Studio):**

```
┌────────────────────────────────────────────────────────────┐
│  Logcat                                                    │
├────────────────────────────────────────────────────────────┤
│  Filter: package:com.roadmonitor                           │
│  ────────────────────────────────────────────────────────  │
│                                                            │
│  12:30:15.234  I  SensorMonitoringService: Service created│
│  12:30:15.456  I  SensorMonitoringService: Sensors reg... │
│  12:30:15.678  I  SensorMonitoringService: Location up... │
│  12:30:15.890  I  SensorMonitoringService: Monitoring ... │
│  12:30:45.123  I  SensorMonitoringService: Z-axis spike...│
│  12:30:45.234  I  SensorMonitoringService: Event evalu... │
│  12:30:45.345  I  SensorMonitoringService: All filters... │
│  12:30:45.456  I  SensorMonitoringService: Classified ... │
│  12:30:45.567  I  ValidationDialogActivity: Dialog sho... │
│  12:30:48.123  I  ValidationDialogActivity: User selec... │
│  12:30:48.234  I  ValidationDialogActivity: Event sent... │
│  12:30:48.345  I  ValidationDialogActivity: Response: 200│
│                                                            │
└────────────────────────────────────────────────────────────┘
```

---

## ✅ Success Indicators

You know everything is working when you see:

1. ✅ **Gradle sync successful** - Green checkmark in Android Studio
2. ✅ **Emulator boots** - Android home screen visible
3. ✅ **App installs** - "BUILD SUCCESSFUL" message
4. ✅ **Permissions granted** - All three permission dialogs accepted
5. ✅ **Notification visible** - "Road Monitor Active" in notification shade
6. ✅ **Dialog appears** - Validation dialog shows after Z-axis spike
7. ✅ **Logs visible** - Logcat shows service and event messages

---

## 🎯 Quick Visual Checklist

```
Step 1: SDK Path Updated          ✅ local.properties file saved
Step 2: Project Opened             ✅ Android Studio shows project files
Step 3: Gradle Synced              ✅ "BUILD SUCCESSFUL" message
Step 4: Emulator Created           ✅ Device appears in Device Manager
Step 5: Emulator Started           ✅ Android home screen visible
Step 6: Location Enabled           ✅ Location toggle ON in Settings
Step 7: App Installed              ✅ "Installed on 1 device" message
Step 8: Permissions Granted        ✅ All three dialogs accepted
Step 9: Service Running            ✅ Notification visible
Step 10: Event Triggered           ✅ Z-axis set to 15 and back
Step 11: Dialog Appeared           ✅ Validation dialog shows
Step 12: Logs Visible              ✅ Logcat shows event messages
```

---

## 🎉 Congratulations!

If you see all these screens and indicators, your Road Anomaly Detection App is working perfectly!

**Next:** Test on a real device while driving to detect actual road anomalies!

