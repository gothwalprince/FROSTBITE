# FROSTBITE

FROSTBITE is an Android application built with Kotlin, Jetpack Compose, and Material 3.

> **Project Status:** Phase 1 foundation. The application currently renders a minimal temporary dark Material 3 interface displaying `FROSTBITE` while the architecture and distribution readiness are established.

## Tech Stack

- **Language:** Kotlin (via AGP 9 built-in Kotlin, Compose Compiler `2.2.21`)
- **UI:** Jetpack Compose (BOM `2026.08.00`) + Material 3
- **Architecture:** MVVM + Unidirectional Data Flow (UDF)
- **Build System:** Gradle `9.6.0` (Kotlin DSL + `gradle/libs.versions.toml` version catalog)
- **Android Gradle Plugin:** `9.5.0`
- **JDK:** 21
- **SDK:** `minSdk = 26`, `compileSdk = 37`, `targetSdk = 37`
- **Application ID:** `com.thevengeance.frostbite` (debug builds use `.debug` suffix)
- **Monetization:** Free; no advertisements, billing, or tracking SDKs.

## Project Structure

```text
FROSTBITE/
├── app/
│   ├── build.gradle.kts
│   ├── proguard-rules.pro
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── java/com/thevengeance/frostbite/
│       │   ├── MainActivity.kt
│       │   └── ui/
│       │       ├── home/
│       │       │   ├── HomeScreen.kt
│       │       │   ├── HomeUiState.kt
│       │       │   └── HomeViewModel.kt
│       │       └── theme/
│       │           ├── Theme.kt
│       │           └── Type.kt
│       └── res/values/
│           ├── strings.xml
│           └── themes.xml
├── docs/
│   ├── ARCHITECTURE.md
│   └── RELEASE_AND_VERSIONING.md
├── gradle/
│   ├── libs.versions.toml
│   └── wrapper/
├── build.gradle.kts
├── gradle.properties
└── settings.gradle.kts
```

## Build Instructions

### Prerequisites

- **JDK 21** (set `JAVA_HOME` to your JDK 21 installation)
- **Android SDK** with Platform API 37 installed
- `local.properties` in the project root (gitignored) pointing to your SDK:
  ```properties
  sdk.dir=C\:\\Users\\<user>\\AppData\\Local\\Android\\Sdk
  ```

### Build Debug APK

```powershell
.\gradlew.bat clean assembleDebug --no-daemon
```

Generated APK output:
`app/build/outputs/apk/debug/app-debug.apk`

## Documentation

- [Architecture Overview](docs/ARCHITECTURE.md)
- [Release & Versioning](docs/RELEASE_AND_VERSIONING.md)
- [Contributing Guidelines](CONTRIBUTING.md)
- [Changelog](CHANGELOG.md)
- [License Notice](LICENSE)
