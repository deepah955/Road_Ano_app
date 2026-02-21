# 🔧 Fix Emulator Path Error on Windows

## Problem
You're seeing this error:
```
Error fetching your Android emulators! Make sure your path is correct.
Try running this command: "~\Library\Android\sdk\emulator\emulator" -list-avds
```

This is a Mac path (`~/Library`) but you're on Windows!

---

## ✅ Solution: Fix Android Studio Emulator Path

### Method 1: Set Environment Variable (Recommended)

1. **Open System Environment Variables**
   - Press `Windows + R`
   - Type: `sysdm.cpl`
   - Press Enter
   - Click "Advanced" tab
   - Click "Environment Variables" button

2. **Add ANDROID_HOME Variable**
   - In "User variables" section, click "New"
   - Variable name: `ANDROID_HOME`
   - Variable value: `C:\Users\deepa\AppData\Local\Android\Sdk`
   - Click "OK"

3. **Add ANDROID_SDK_ROOT Variable**
   - Click "New" again
   - Variable name: `ANDROID_SDK_ROOT`
   - Variable value: `C:\Users\deepa\AppData\Local\Android\Sdk`
   - Click "OK"

4. **Update PATH Variable**
   - In "User variables", find and select "Path"
   - Click "Edit"
   - Click "New"
   - Add: `C:\Users\deepa\AppData\Local\Android\Sdk\emulator`
   - Click "New" again
   - Add: `C:\Users\deepa\AppData\Local\Android\Sdk\platform-tools`
   - Click "OK" on all windows

5. **Restart Android Studio**
   - Close Android Studio completely
   - Open it again
   - Try creating emulator again

---

### Method 2: Verify SDK Installation

1. **Check if SDK is actually installed**
   
   Open Command Prompt and run:
   ```cmd
   dir "C:\Users\deepa\AppData\Local\Android\Sdk"
   ```

   You should see folders like:
   - build-tools
   - emulator
   - platform-tools
   - platforms
   - tools

2. **If folders are missing, install SDK:**
   - Open Android Studio
   - Click "More Actions" → "SDK Manager"
   - In "SDK Platforms" tab, check:
     - ✅ Android 13.0 (Tiramisu) API 33
   - In "SDK Tools" tab, check:
     - ✅ Android SDK Build-Tools
     - ✅ Android Emulator
     - ✅ Android SDK Platform-Tools
     - ✅ Intel x86 Emulator Accelerator (HAXM)
   - Click "Apply" and wait for installation

---

### Method 3: Create Emulator via Command Line

If Android Studio Device Manager still has issues, create emulator manually:

1. **Open Command Prompt**

2. **List available system images:**
   ```cmd
   "C:\Users\deepa\AppData\Local\Android\Sdk\cmdline-tools\latest\bin\sdkmanager" --list
   ```

3. **Install system image (if not installed):**
   ```cmd
   "C:\Users\deepa\AppData\Local\Android\Sdk\cmdline-tools\latest\bin\sdkmanager" "system-images;android-33;google_apis;x86_64"
   ```

4. **Create AVD:**
   ```cmd
   "C:\Users\deepa\AppData\Local\Android\Sdk\cmdline-tools\latest\bin\avdmanager" create avd -n Road_Monitor_Test -k "system-images;android-33;google_apis;x86_64" -d "pixel_5"
   ```

5. **List AVDs to verify:**
   ```cmd
   "C:\Users\deepa\AppData\Local\Android\Sdk\emulator\emulator" -list-avds
   ```

6. **Start emulator:**
   ```cmd
   "C:\Users\deepa\AppData\Local\Android\Sdk\emulator\emulator" -avd Road_Monitor_Test
   ```

---

### Method 4: Fix Android Studio Configuration

1. **Open Android Studio Settings**
   - File → Settings (or Ctrl + Alt + S)

2. **Go to Appearance & Behavior → System Settings → Android SDK**

3. **Verify SDK Location:**
   - Should show: `C:\Users\deepa\AppData\Local\Android\Sdk`
   - If different, click "Edit" and browse to correct location

4. **Click "Apply" and "OK"**

5. **Restart Android Studio**

---

### Method 5: Reinstall Android Studio (Last Resort)

If nothing works:

1. **Uninstall Android Studio**
   - Settings → Apps → Android Studio → Uninstall

2. **Delete SDK folder (backup first if needed)**
   ```cmd
   rmdir /s "C:\Users\deepa\AppData\Local\Android\Sdk"
   ```

3. **Download fresh Android Studio**
   - Go to: https://developer.android.com/studio
   - Download latest version
   - Install with default settings

4. **Let it download SDK automatically**

---

## 🧪 Test if Fixed

After applying any method above, test:

1. **Open Command Prompt**

2. **Run this command:**
   ```cmd
   "C:\Users\deepa\AppData\Local\Android\Sdk\emulator\emulator" -list-avds
   ```

3. **Expected output:**
   - If emulator exists: Shows emulator name
   - If no emulator: Shows nothing (but no error)
   - If error: SDK path is still wrong

---

## 🎯 Quick Fix Commands

Run these in Command Prompt (as Administrator):

```cmd
REM Set environment variables
setx ANDROID_HOME "C:\Users\deepa\AppData\Local\Android\Sdk"
setx ANDROID_SDK_ROOT "C:\Users\deepa\AppData\Local\Android\Sdk"
setx PATH "%PATH%;C:\Users\deepa\AppData\Local\Android\Sdk\emulator;C:\Users\deepa\AppData\Local\Android\Sdk\platform-tools"

REM Verify SDK exists
dir "C:\Users\deepa\AppData\Local\Android\Sdk"

REM List emulators
"C:\Users\deepa\AppData\Local\Android\Sdk\emulator\emulator" -list-avds
```

**Then restart Android Studio!**

---

## 🔍 Troubleshooting

### Error: "The system cannot find the path specified"
**Solution:** SDK is not installed at that location
- Open Android Studio → SDK Manager
- Install Android SDK

### Error: "HAXM is not installed"
**Solution:** Install Intel HAXM
- SDK Manager → SDK Tools → Intel x86 Emulator Accelerator (HAXM)
- Or download from: https://github.com/intel/haxm/releases

### Error: "Virtualization is not enabled"
**Solution:** Enable in BIOS
1. Restart computer
2. Enter BIOS (usually F2, F10, or Del key)
3. Find "Virtualization Technology" or "VT-x"
4. Enable it
5. Save and exit

---

## ✅ Verification Checklist

After fixing, verify:

- [ ] Environment variables set (ANDROID_HOME, ANDROID_SDK_ROOT)
- [ ] PATH includes emulator and platform-tools
- [ ] Android Studio restarted
- [ ] SDK Manager shows SDK installed
- [ ] Command `emulator -list-avds` works
- [ ] Can create AVD in Device Manager

---

## 🎉 Once Fixed

After the path is fixed:

1. **Open Android Studio**
2. **Tools → Device Manager**
3. **Click "Create Device"**
4. **Select Pixel 5**
5. **Select API 33 (Tiramisu)**
6. **Click Finish**
7. **Start emulator**

Should work now! ✅

---

## 📞 Still Having Issues?

If you still see the error:

1. **Check if SDK is really installed:**
   ```cmd
   dir "C:\Users\deepa\AppData\Local\Android\Sdk\emulator"
   ```
   Should show `emulator.exe`

2. **Check Android Studio version:**
   - Help → About
   - Should be latest version (2023.x or newer)

3. **Try using physical device instead:**
   - Enable USB Debugging on phone
   - Connect via USB
   - Select phone in Android Studio
   - Run app directly on phone

---

## 💡 Alternative: Use Physical Device

If emulator continues to have issues, testing on a real phone is actually better:

1. **Enable Developer Options on your phone:**
   - Settings → About Phone
   - Tap "Build Number" 7 times

2. **Enable USB Debugging:**
   - Settings → Developer Options
   - Toggle "USB Debugging" ON

3. **Connect phone via USB**

4. **In Android Studio:**
   - Phone will appear in device dropdown
   - Click Run
   - App installs on real phone

5. **Test on real roads!**
   - Much more accurate than emulator
   - Real sensor data
   - Real GPS movement

---

## 🚀 Next Steps

Once emulator path is fixed:

1. Create emulator (Pixel 5, API 33)
2. Start emulator
3. Run app
4. Grant permissions
5. Test with Virtual Sensors

See **DETAILED_SETUP_STEPS.md** for complete instructions!
