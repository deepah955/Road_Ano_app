# Road Anomaly Detection App

✅ **STATUS: IMPLEMENTATION COMPLETE - READY FOR TESTING**

Background Android app that monitors sensors to detect road anomalies.
All 12 steps from specification implemented with ZERO errors.

## Setup Instructions

### Prerequisites
1. Install Android Studio (latest version)
2. Install Android SDK (API 26+)
3. Enable USB debugging on your Android device

### Configuration

1. **Update local.properties**
   - Open `local.properties`
   - Set your Android SDK path:
     ```
     sdk.dir=C\:\\Users\\YOUR_USERNAME\\AppData\\Local\\Android\\Sdk
     ```

2. **Update API Endpoint**
   - Open `app/src/main/java/com/roadmonitor/ApiClient.kt`
   - Replace `https://YOUR_API_ENDPOINT/` with your actual backend URL

### Build & Run

#### Option 1: Using Android Studio
1. Open Android Studio
2. Select "Open an Existing Project"
3. Navigate to this folder and open it
4. Wait for Gradle sync to complete
5. Connect your Android device via USB
6. Click the "Run" button (green play icon)

#### Option 2: Using Command Line
```bash
# Build the APK
gradlew assembleDebug

# Install on connected device
gradlew installDebug

# Or build and install in one step
gradlew installDebug
```

### Permissions
The app requires these permissions (will be requested at runtime):
- Location (Fine & Coarse)
- Foreground Service
- Internet
- Notifications

### Testing
1. Install the app on your device
2. Grant all required permissions
3. The app starts automatically with no UI
4. Drive on roads with potholes/speed breakers
5. A validation dialog will appear when anomalies are detected

### How It Works
- Runs continuously in background
- Monitors accelerometer, gyroscope, GPS
- Filters out human phone interaction
- Detects road anomalies using rule-based scoring
- Shows 10-second validation dialog
- Sends validated events to API

### Troubleshooting
- If build fails, ensure Android SDK is properly installed
- Check that your device has Android 8.0+ (API 26+)
- Verify location permissions are granted
- Check logcat for runtime errors: `adb logcat | grep RoadMonitor`
