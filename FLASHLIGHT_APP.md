# Flashlight Android App

This repository now includes a simple Android mobile application that can turn the device flashlight **ON** and **OFF**.

## Project location

- `app/` – Android app module
- `app/src/main/java/com/example/flashlight/MainActivity.kt` – app logic for flashlight control
- `app/src/main/res/layout/activity_main.xml` – app UI
- `app/src/main/AndroidManifest.xml` – app permissions and activity declaration

## What it does

- Checks if the device supports flashlight hardware.
- Requests `CAMERA` permission when needed.
- Toggles torch mode via `CameraManager.setTorchMode(...)`.
- Automatically turns off the flashlight when the app is paused.

## Build steps (Android Studio)

1. Open this folder in Android Studio.
2. Let Gradle sync.
3. Run the app on a real device (flashlight hardware required).

## Notes

- Most emulators do not support real torch hardware.
- If permission is denied, the app shows a helpful message.
