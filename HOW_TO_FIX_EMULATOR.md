# 🔧 Quick Fix for Emulator Path Error

## The Problem
You're seeing this error:
```
Error fetching your Android emulators! Make sure your path is correct.
Try running this command: "~\Library\Android\sdk\emulator\emulator" -list-avds
```

This happens because Android Studio is looking for the SDK in the wrong location.

---

## ⚡ Quick Fix (Choose One Method)

### Method 1: Run the Fix Script (Easiest)

**Option A: Using Batch File**
1. Right-click on `fix-emulator-path.bat`
2. Select **"Run as administrator"**
3. Wait for script to complete
4. **Close and restart Android Studio**
5. Try creating emulator again

**Option B: Using PowerShell**
1. Right-click on `fix-emulator-path.ps1`
2. Select **"Run with PowerShell"**
3. If you see security warning, type: `Set-ExecutionPolicy -Scope Process -ExecutionPolicy Bypass`
4. Run the script again
5. **Close and restart Android Studio**
6. Try creating emulator again

---

### Method 2: Manual Fix (5 minutes)

1. **Press Windows + R**
2. Type: `sysdm.cpl` and press Enter
3. Click **"Advanced"** tab
4. Click **"Environment Variables"** button
5. In "User variables" section, click **"New"**
6. Add these variables:
   - Variable name: `ANDROID_HOME`
   - Variable value: `C:\Users\deepa\AppData\Local\Android\Sdk`
   - Click OK
7. Click **"New"** again:
   - Variable name: `ANDROID_SDK_ROOT`
   - Variable value: `C:\Users\deepa\AppData\Local\Android\Sdk`
   - Click OK
8. Find and select **"Path"** variable, click **"Edit"**
9. Click **"New"** and add: `C:\Users\deepa\AppData\Local\Android\Sdk\emulator`
10. Click **"New"** and add: `C:\Users\deepa\AppData\Local\Android\Sdk\platform-tools`
11. Click **OK** on all windows
12. **Close and restart Android Studio**

---

### Method 3: Verify SDK is Installed

Before fixing paths, make sure SDK is actually installed:

1. Open Command Prompt
2. Run:
   ```cmd
   dir "C:\Users\deepa\AppData\Local\Android\Sdk"
   ```
3. You should see folders like:
   - build-tools
   - emulator
   - platform-tools
   - platforms

**If these folders don't exist:**
1. Open Android Studio
2. Click **"More Actions"** → **"SDK Manager"**
3. In **"SDK Tools"** tab, check:
   - ✅ Android SDK Build-Tools
   - ✅ Android Emulator
   - ✅ Android SDK Platform-Tools
   - ✅ Intel x86 Emulator Accelerator (HAXM)
4. Click **"Apply"**
5. Wait for installation
6. Then run the fix script again

---

## ✅ Verify the Fix

After applying the fix:

1. **Open Command Prompt**
2. **Run this command:**
   ```cmd
   "C:\Users\deepa\AppData\Local\Android\Sdk\emulator\emulator" -list-avds
   ```
3. **Expected result:**
   - No error message = Fixed! ✅
   - Shows emulator names (if any exist)
   - Shows nothing (if no emulators created yet)

---

## 🎯 After Fix is Applied

1. **Close Android Studio completely** (very important!)
2. **Reopen Android Studio**
3. **Open your project**
4. **Tools → Device Manager**
5. **Click "Create Device"**
6. **Select Pixel 5**
7. **Select API 33 (Tiramisu)**
8. **Click Finish**
9. **Start emulator** (click ▶️)

Should work now! ✅

---

## 🐛 Still Not Working?

### Check 1: Is SDK really installed?
```cmd
dir "C:\Users\deepa\AppData\Local\Android\Sdk\emulator\emulator.exe"
```
Should show the file. If not, install SDK via SDK Manager.

### Check 2: Is virtualization enabled?
1. Open Task Manager (Ctrl + Shift + Esc)
2. Go to "Performance" tab
3. Click "CPU"
4. Look for "Virtualization: Enabled"
5. If disabled, enable in BIOS

### Check 3: Try creating emulator via command line
```cmd
"C:\Users\deepa\AppData\Local\Android\Sdk\cmdline-tools\latest\bin\avdmanager" create avd -n Test_Emulator -k "system-images;android-33;google_apis;x86_64" -d "pixel_5"
```

---

## 💡 Alternative: Use Physical Device

If emulator continues to have issues, use a real phone:

1. **Enable USB Debugging on your phone:**
   - Settings → About Phone
   - Tap "Build Number" 7 times
   - Settings → Developer Options
   - Enable "USB Debugging"

2. **Connect phone via USB**

3. **In Android Studio:**
   - Your phone will appear in device dropdown
   - Click Run
   - App installs on phone

4. **Test on real roads!**
   - More accurate than emulator
   - Real sensor data
   - Real GPS

---

## 📞 Need More Help?

See **FIX_EMULATOR_PATH.md** for detailed troubleshooting steps.

---

## 🎉 Summary

1. Run `fix-emulator-path.bat` as administrator
2. Restart Android Studio
3. Create emulator in Device Manager
4. Done! ✅

If that doesn't work, use a physical device for testing (actually better for this app!).
