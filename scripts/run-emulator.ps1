# run-emulator.ps1
# Starts the Android emulator and waits until boot is complete.
# Usage: .\scripts\run-emulator.ps1
# After the emulator is ready, run: .\gradlew.bat connectedDebugAndroidTest --no-daemon

$ErrorActionPreference = "Stop"

$sdkDir  = "C:\Users\jerry.ace.p.ferreria\Documents\AI\Mobile\FortuneCookie\.tools\android-sdk"
$avdName = "pixel_35"

$emulator = "$sdkDir\emulator\emulator.exe"
$adb      = "$sdkDir\platform-tools\adb.exe"

if (-not (Test-Path $emulator)) {
    Write-Error "Emulator not found at: $emulator"
    exit 1
}
if (-not (Test-Path $adb)) {
    Write-Error "adb not found at: $adb"
    exit 1
}

Write-Host "Starting AVD '$avdName'..."
Start-Process -FilePath $emulator -ArgumentList "-avd", $avdName, "-no-snapshot-load" -WindowStyle Normal

Write-Host "Waiting for device to come online..."
& $adb wait-for-device

Write-Host "Waiting for boot to complete (this may take 1-3 minutes)..."
$timeout   = 180   # seconds
$interval  = 5
$elapsed   = 0
$bootDone  = $false

while ($elapsed -lt $timeout) {
    $status = & $adb shell getprop sys.boot_completed 2>$null
    if ($status -and $status.Trim() -eq "1") {
        $bootDone = $true
        break
    }
    Start-Sleep -Seconds $interval
    $elapsed += $interval
    Write-Host "  ... still booting ($elapsed s elapsed)"
}

if ($bootDone) {
    Write-Host ""
    Write-Host "Emulator is ready. Run instrumentation tests with:"
    Write-Host "  .\gradlew.bat connectedDebugAndroidTest --no-daemon"
} else {
    Write-Warning "Boot did not complete within $timeout seconds. The emulator may still be loading."
    Write-Warning "Try running the test command once the emulator home screen is visible."
}
