
# Automated Malware Detection Test with Appium & Avast Mobile Security

## Objective
Automate the scenario: Verify that a known malware sample app is detected and removed by Avast Mobile Security on Android.

## Prerequisites
- Android device/emulator with animations disabled (recommended)
- Install F-Secure AV Test app: Download the APK from a trusted source and place it at `apks/fsecure.apk`
- Install Avast Mobile Security: Download the APK from a trusted source and place it at `apks/avast.apk`
- Appium server running
- Java & Maven installed
- ADB installed and in PATH

## Setup Instructions
1. Download the APKs:
   - F-Secure AV Test: Search for "F-Secure AV Test APK" from a trusted APK site and save as `apks/fsecure.apk`
   - Avast Mobile Security: Search for "Avast Mobile Security APK" from a trusted APK site and save as `apks/avast.apk`
2. Start Android emulator or connect device
3. Start Appium server
4. Run tests:
   ```
   mvn test
   ```

The framework will automatically check if the apps are installed and install them if not found.

## Setup Instructions
1. Clone/download this project.
2. Update `BaseTest.java` with your device/emulator and app details.
3. Start Appium server.
4. Run tests:
	```
	mvn test
	```

## Test Logic
- Launch Avast Mobile Security
- Complete onboarding/setup screens (permissions)
- Start Smart Scan
- Verify F-Secure AV Test app is detected as a threat
- Remove the threat via Avast
- Confirm the threat is uninstalled (by re-scan or absence)

## Notes
- Page Object Model is used for maintainability
- Element locators (IDs/XPaths) may need adjustment for your device/app version
- Real or emulated devices supported

---
For questions or improvements, update the README or contact the maintainer.
