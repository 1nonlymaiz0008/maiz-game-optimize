# Maiz Game Optimize

A Kotlin + Jetpack Compose Android starter project with a dark cyan/gold gaming dashboard and a GitHub Actions debug APK workflow.

## Build
Open the project in Android Studio and sync Gradle, or run:

```bash
gradle assembleDebug
```

The APK is generated at `app/build/outputs/apk/debug/app-debug.apk`.

## Important safety notes
- The current version is a UI and safe-controls starter, not a root/Shizuku optimizer.
- FPS and CPU values are shown as unavailable rather than fabricated.
- Android and OEM restrictions remain in force. No thermal-throttling bypass or blanket process killing is included.
- Privileged operations, DNS VPN, real ping benchmarking, and Shizuku support require separate implementation and device testing.
- GitHub Actions uploads the debug APK as an artifact for 14 days.
