# CLAUDE.md - SpotFix Android

## Project Overview

SpotFix is a home-repair helper for Android. Users photograph a household issue, pick the matching repair, and follow step-by-step instructions with YouTube videos. v1.0 does not run on-device object detection.

**Key Features:**
- Camera capture and gallery import
- Manual home-repair issue picker
- Repair guides with tools, materials, steps, and safety tips
- YouTube video links and search intents

## Quick Reference

```bash
# Build
./gradlew assembleDebug

# Run tests
./gradlew testDebugUnitTest

# Lint
./gradlew lintDebug

# Release bundle (requires signing credentials for a signed AAB)
./gradlew bundleRelease
```

## Architecture

**Pattern:** MVVM with Jetpack Compose and StateFlow

```
Navigation.kt (NavHost)
 │
 ├── SplashScreen.kt
 ├── CameraScreen.kt ─────┐
 ├── ResultScreen.kt ─────┼── CameraViewModel (StateFlow)
 └── AdviceScreen.kt ─────┘
 │
 RepairCatalog (built-in guides)
```

## Project Structure

```
app/src/main/java/com/spotfix/android/
├── MainActivity.kt
├── Navigation.kt
├── data/RepairCatalog.kt
├── model/RepairGuide.kt
├── ui/screen/
├── utils/
└── viewmodel/CameraViewModel.kt
```

## Build Configuration

- **Min SDK:** 24
- **Target SDK:** 36
- **Compile SDK:** 36
- **Package:** `com.spotfix.android`
- **versionName:** `1.0`

Release signing uses `SPOTFIX_KEYSTORE_PATH`, `SPOTFIX_KEYSTORE_PASSWORD`, `SPOTFIX_KEY_ALIAS`, and `SPOTFIX_KEY_PASSWORD`, or an untracked `keystore.properties` file. Never commit keystores.

## Testing

```bash
./gradlew testDebugUnitTest
```

## Git Workflow

- Main branch: `main`
- Commit messages: Imperative mood, concise description
