# Rotate Control (Android 10+)

A small Android app with three screen modes: Auto, Portrait, and Landscape, plus a home-screen widget.

## Build an APK from an Android phone using GitHub Actions

This project includes a cloud build workflow. You need a free GitHub account; no PC or local Android SDK is required.

1. Download and extract this project ZIP on your phone.
2. Open https://github.com in your browser and sign in (create a free account if needed).
3. Create a new repository. Name it `RotateControl`; choose **Public** or **Private**. Do not add a README, .gitignore, or license (the project already has its files).
4. In the new repository, choose **Add file → Upload files**. Upload the contents of the extracted `RotateControl` folder, including the hidden `.github` folder. If your phone's file picker hides `.github`, use the GitHub website's upload flow in desktop mode or a ZIP-aware file manager; the workflow file must end up at `.github/workflows/android.yml`.
5. Commit the uploaded files to the `main` branch.
6. Open the repository's **Actions** tab. Select **Build Android APK**, then **Run workflow** if it has not started automatically. Wait for the green check mark.
7. Open the completed workflow run, scroll to **Artifacts**, and download `RotateControl-debug-apk`.
8. Extract the downloaded artifact ZIP. Tap `app-debug.apk` to install it. If Android asks, allow your browser or file manager to install unknown apps.

## First launch

Open Rotate Control and choose a mode. Android will show the system screen for **Modify system settings**; enable it for Rotate Control. Then the app buttons and home-screen widget can change orientation.

## Notes

- Minimum Android version: 6.0; designed to work on Android 10.
- The app requests `WRITE_SETTINGS`, which is needed to change Android's global rotation settings.
- It does not request internet, contacts, SMS, camera, microphone, photos, or location permissions. GitHub Actions uses internet only to download build dependencies and publish the APK artifact.
- This is a debug APK for personal installation, not a Play Store release.
