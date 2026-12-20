# SpotFix

<p align="center">
  <img src="https://img.shields.io/badge/Android-3DDC84?style=for-the-badge&logo=android&logoColor=white" alt="Android">
  <img src="https://img.shields.io/badge/Kotlin-0095D5?style=for-the-badge&logo=kotlin&logoColor=white" alt="Kotlin">
  <img src="https://img.shields.io/badge/Jetpack%20Compose-4285F4?style=for-the-badge&logo=jetpackcompose&logoColor=white" alt="Jetpack Compose">
</p>

## Overview

**SpotFix** is a home-repair helper for Android. Photograph the problem (or import a photo), pick the closest issue, and follow step-by-step repair instructions with tools, materials, safety tips, and YouTube videos.

v1.0 uses a manual issue picker. Automatic photo diagnosis is planned for v1.1.

## Key Features

- Live camera capture and gallery import
- Photo preview before choosing a repair
- Manual home-repair issue picker (drywall, plumbing, toilet, drain, outlet/switch, and more)
- Step-by-step guides with tools, materials, and safety tips
- YouTube video links and YouTube search for each repair
- Works without an account or custom ML model

## Technical Stack

- **Language**: Kotlin
- **UI**: Jetpack Compose (Material3)
- **Camera**: CameraX
- **Architecture**: MVVM with ViewModel + StateFlow
- **compileSdk / targetSdk**: 36
- **minSdk**: 24
- **applicationId**: `com.spotfix.android`
- **versionName**: `1.0`

## Getting Started

### Prerequisites
- Android Studio Hedgehog or newer
- JDK 17 or higher
- Android SDK with API level 36

### Build and test

```bash
./gradlew assembleDebug
./gradlew testDebugUnitTest
./gradlew lintDebug
```

### Required permission
- **Camera**: live preview and photo capture. Gallery import uses the system photo picker and does not require storage permission.

## Release signing

Do **not** commit keystores or passwords. Release signing reads either environment variables or an untracked `keystore.properties` file at the repository root.

Environment variables:

- `SPOTFIX_KEYSTORE_PATH`
- `SPOTFIX_KEYSTORE_PASSWORD`
- `SPOTFIX_KEY_ALIAS`
- `SPOTFIX_KEY_PASSWORD`

`keystore.properties` format:

```properties
storeFile=/absolute/path/to/spotfix-release.jks
storePassword=your-keystore-password
keyAlias=spotfix
keyPassword=your-key-password
```

If none of these values are present, debug builds, unit tests, and lint still succeed. Release tasks produce an unsigned artifact unless signing credentials are provided.

```bash
./gradlew bundleRelease
```

See `keystore.properties.example` for a template.

## License

This project is licensed under the MIT License.
