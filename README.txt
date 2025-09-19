USB Tether Tile - Android Studio Project
=======================================

Package name: com.hshrivas.usbtether
What this does:
  - Provides a Quick Settings Tile (named "USB Tether") which, when tapped,
    will open the Android USB Tethering settings screen so you can quickly enable tethering.

Files included:
  - app/src/main/AndroidManifest.xml
  - app/src/main/java/com/hshrivas/usbtether/UsbTetherTileService.java
  - app/src/main/res/drawable/ic_usb.png  (48x48 PNG icon)
  - build.gradle (project)
  - app/build.gradle (module)
  - settings.gradle
  - README (this file)

How to build (recommended):
  1. Install Android Studio on your computer (https://developer.android.com/studio).
  2. Open Android Studio -> 'Open' -> select the folder that contains this project (the folder with settings.gradle).
  3. Let Gradle sync. It may prompt to install the Android SDK/command-line tools if missing.
  4. Build -> Build Bundle(s) / APK(s) -> Build APK(s).
  5. Once built, locate the APK (typically under app/build/outputs/apk/debug/app-debug.apk) and install it on your phone.

Notes:
  - This project targets Android SDK 33; adjust compileSdk/minSdk if needed.
  - No launcher activity included; the app appears as a Tile to Quick Settings. To add it:
     * Install the APK on the phone.
     * Pull down the notification shade, edit Quick Settings (pencil icon), find "USB Tether" and add it.
  - If you need an unsigned debug APK immediately but cannot run Android Studio, I can guide you through building it on your machine or via command line.
