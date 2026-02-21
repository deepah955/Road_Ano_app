@echo off
echo ========================================
echo   Android Emulator Path Fix Script
echo ========================================
echo.

REM Set SDK path
set SDK_PATH=C:\Users\deepa\AppData\Local\Android\Sdk

echo Step 1: Checking if Android SDK exists...
if exist "%SDK_PATH%" (
    echo [OK] SDK found at: %SDK_PATH%
) else (
    echo [ERROR] SDK not found at: %SDK_PATH%
    echo Please install Android SDK first!
    echo Open Android Studio - SDK Manager - Install SDK
    pause
    exit /b 1
)

echo.
echo Step 2: Setting environment variables...

REM Set ANDROID_HOME
setx ANDROID_HOME "%SDK_PATH%" >nul 2>&1
if %ERRORLEVEL% EQU 0 (
    echo [OK] ANDROID_HOME set
) else (
    echo [ERROR] Failed to set ANDROID_HOME
)

REM Set ANDROID_SDK_ROOT
setx ANDROID_SDK_ROOT "%SDK_PATH%" >nul 2>&1
if %ERRORLEVEL% EQU 0 (
    echo [OK] ANDROID_SDK_ROOT set
) else (
    echo [ERROR] Failed to set ANDROID_SDK_ROOT
)

REM Add to PATH
setx PATH "%PATH%;%SDK_PATH%\emulator;%SDK_PATH%\platform-tools" >nul 2>&1
if %ERRORLEVEL% EQU 0 (
    echo [OK] PATH updated
) else (
    echo [ERROR] Failed to update PATH
)

echo.
echo Step 3: Verifying SDK components...

if exist "%SDK_PATH%\emulator\emulator.exe" (
    echo [OK] Emulator found
) else (
    echo [ERROR] Emulator not found
    echo Install via SDK Manager in Android Studio
)

if exist "%SDK_PATH%\platform-tools\adb.exe" (
    echo [OK] ADB found
) else (
    echo [ERROR] ADB not found
    echo Install via SDK Manager in Android Studio
)

echo.
echo Step 4: Testing emulator command...

if exist "%SDK_PATH%\emulator\emulator.exe" (
    "%SDK_PATH%\emulator\emulator.exe" -list-avds
    if %ERRORLEVEL% EQU 0 (
        echo [OK] Emulator command works!
    ) else (
        echo [WARNING] Emulator command returned error
    )
) else (
    echo [ERROR] Cannot test - emulator.exe not found
)

echo.
echo ========================================
echo   Fix Complete!
echo ========================================
echo.
echo IMPORTANT: You must restart Android Studio!
echo.
echo Next steps:
echo 1. Close Android Studio completely
echo 2. Reopen Android Studio
echo 3. Tools - Device Manager
echo 4. Create Device - Pixel 5 - API 33
echo.

pause
