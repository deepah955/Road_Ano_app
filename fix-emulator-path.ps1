# PowerShell Script to Fix Android Emulator Path on Windows
# Run this as Administrator

Write-Host "========================================" -ForegroundColor Cyan
Write-Host "  Android Emulator Path Fix Script" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

# Define SDK path
$sdkPath = "C:\Users\deepa\AppData\Local\Android\Sdk"

Write-Host "Step 1: Checking if Android SDK exists..." -ForegroundColor Yellow
if (Test-Path $sdkPath) {
    Write-Host "✓ SDK found at: $sdkPath" -ForegroundColor Green
} else {
    Write-Host "✗ SDK not found at: $sdkPath" -ForegroundColor Red
    Write-Host "Please install Android SDK first!" -ForegroundColor Red
    Write-Host "Open Android Studio → SDK Manager → Install SDK" -ForegroundColor Yellow
    pause
    exit
}

Write-Host ""
Write-Host "Step 2: Setting environment variables..." -ForegroundColor Yellow

# Set ANDROID_HOME
[System.Environment]::SetEnvironmentVariable("ANDROID_HOME", $sdkPath, [System.EnvironmentVariableTarget]::User)
Write-Host "✓ ANDROID_HOME set to: $sdkPath" -ForegroundColor Green

# Set ANDROID_SDK_ROOT
[System.Environment]::SetEnvironmentVariable("ANDROID_SDK_ROOT", $sdkPath, [System.EnvironmentVariableTarget]::User)
Write-Host "✓ ANDROID_SDK_ROOT set to: $sdkPath" -ForegroundColor Green

# Update PATH
$currentPath = [System.Environment]::GetEnvironmentVariable("Path", [System.EnvironmentVariableTarget]::User)
$emulatorPath = "$sdkPath\emulator"
$platformToolsPath = "$sdkPath\platform-tools"

if ($currentPath -notlike "*$emulatorPath*") {
    $newPath = "$currentPath;$emulatorPath"
    [System.Environment]::SetEnvironmentVariable("Path", $newPath, [System.EnvironmentVariableTarget]::User)
    Write-Host "✓ Added emulator to PATH" -ForegroundColor Green
} else {
    Write-Host "✓ Emulator already in PATH" -ForegroundColor Green
}

if ($currentPath -notlike "*$platformToolsPath*") {
    $currentPath = [System.Environment]::GetEnvironmentVariable("Path", [System.EnvironmentVariableTarget]::User)
    $newPath = "$currentPath;$platformToolsPath"
    [System.Environment]::SetEnvironmentVariable("Path", $newPath, [System.EnvironmentVariableTarget]::User)
    Write-Host "✓ Added platform-tools to PATH" -ForegroundColor Green
} else {
    Write-Host "✓ Platform-tools already in PATH" -ForegroundColor Green
}

Write-Host ""
Write-Host "Step 3: Verifying SDK components..." -ForegroundColor Yellow

$components = @(
    @{Name="Emulator"; Path="$sdkPath\emulator\emulator.exe"},
    @{Name="ADB"; Path="$sdkPath\platform-tools\adb.exe"},
    @{Name="AVD Manager"; Path="$sdkPath\cmdline-tools\latest\bin\avdmanager.bat"}
)

foreach ($component in $components) {
    if (Test-Path $component.Path) {
        Write-Host "✓ $($component.Name) found" -ForegroundColor Green
    } else {
        Write-Host "✗ $($component.Name) not found" -ForegroundColor Red
        Write-Host "  Install via SDK Manager in Android Studio" -ForegroundColor Yellow
    }
}

Write-Host ""
Write-Host "Step 4: Testing emulator command..." -ForegroundColor Yellow

try {
    $emulatorExe = "$sdkPath\emulator\emulator.exe"
    if (Test-Path $emulatorExe) {
        $avds = & $emulatorExe -list-avds 2>&1
        if ($LASTEXITCODE -eq 0) {
            Write-Host "✓ Emulator command works!" -ForegroundColor Green
            if ($avds) {
                Write-Host "  Available AVDs:" -ForegroundColor Cyan
                $avds | ForEach-Object { Write-Host "    - $_" -ForegroundColor White }
            } else {
                Write-Host "  No AVDs created yet" -ForegroundColor Yellow
                Write-Host "  Create one in Android Studio Device Manager" -ForegroundColor Yellow
            }
        } else {
            Write-Host "✗ Emulator command failed" -ForegroundColor Red
        }
    } else {
        Write-Host "✗ Emulator executable not found" -ForegroundColor Red
    }
} catch {
    Write-Host "✗ Error testing emulator: $_" -ForegroundColor Red
}

Write-Host ""
Write-Host "========================================" -ForegroundColor Cyan
Write-Host "  Fix Complete!" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""
Write-Host "IMPORTANT: You must restart Android Studio for changes to take effect!" -ForegroundColor Yellow
Write-Host ""
Write-Host "Next steps:" -ForegroundColor Cyan
Write-Host "1. Close Android Studio completely" -ForegroundColor White
Write-Host "2. Reopen Android Studio" -ForegroundColor White
Write-Host "3. Tools → Device Manager" -ForegroundColor White
Write-Host "4. Create Device → Pixel 5 → API 33" -ForegroundColor White
Write-Host ""

pause
