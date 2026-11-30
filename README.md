# DiTz Store Ultimate Performance

Android companion app for **Drag Bike 201m Sunmori** by Mari Berkembang.

> Current scope: launcher + garage concept + local exhaust-audio library. This project does not inject code, patch the game, replace in-game vehicle assets/audio, or bypass anti-cheat.

## Features
- Detects the official game package: `com.MariBerkembang.DragBike201mSunmori`.
- Opens the installed game using Android's package launcher intent.
- DiTz Store garage concept with superbike-inspired profiles.
- Imports audio files into a local library reference using Android Storage Access Framework. Imported audio is **not** applied to the game.
- GitHub Actions builds a debug APK on every push to `main`.

## Build on GitHub
1. Open the **Actions** tab.
2. Select **Android Debug APK**.
3. Wait for the workflow to finish.
4. Download the `DiTzStoreUltimate-debug-apk` artifact from the successful run.

## Local build
Requires JDK 17, Android SDK Platform 35, Android Build Tools, and Gradle 8.9.

```bash
gradle --no-daemon :app:assembleDebug
```

APK output: `app/build/outputs/apk/debug/app-debug.apk`.

## Device test
1. Install Drag Bike 201m Sunmori from Google Play.
2. Install the generated companion APK.
3. Open DiTz Store Ultimate and confirm the game is detected.
4. Tap **BUKA DRAG BIKE 201M**.
5. Import an audio file and confirm it is listed as a library reference only.
6. Play online using the unmodified official game.

## Modding boundary
Actual in-game bike models, engine behavior, exhaust replacement, and multiplayer-safe modifications require a supported mod API, a documented import interface, or authorization/cooperation from the game developer. No anti-cheat evasion or protected-game modification is implemented.

## Version
- App: 0.1.0
- Android application ID: `com.ditzstore.ultimate`
- Minimum Android: 6.0 (API 23)
- Target Android: API 35
