# Super Downloader

Download videos from X (Twitter) on Android, save them to a folder of your choice, and share them from the app.

**Requires Android 10 or newer.** [Download the latest APK](https://github.com/SuperSkypper/Super-Downloader/releases/latest)

## Use

1. Share a post from X to **Downloader**, or paste its link into the app.
2. Choose a preset and tap **Download**. With **Automatic Quality** enabled, downloads start when the app receives a link.
3. Tap **Share** to send the file, or find it in **Download/Super Downloader**. Use **Download Folder** to change the save location.

| Preset | Result |
| --- | --- |
| WhatsApp | Compresses videos over 62 MB toward that size. |
| Audio Only | Extracts the audio as M4A. |
| Highest Quality | Saves the best available video without re-encoding. |
| Custom | Lets you choose a resolution up to the post's maximum. |

Use the gear next to **Share** to set a separate preset for links shared into the app. The history keeps your last 10 downloads.

## Build on Windows

Set JAVA_HOME to JDK 21 and ANDROID_HOME to your Android SDK, then run:

    .\build.bat assembleDebug

The default output is app/build/outputs/apk/debug/app-debug.apk. In a synced folder, set SD_INIT_SCRIPT to a Gradle init script that redirects build output outside that folder.

The GitHub APK is a debug-signed build for sideloading. The app uses third-party services to resolve X links and includes FFmpeg Kit with GPL-licensed x264.
