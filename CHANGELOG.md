# Changelog

All notable changes to **FROSTBITE** will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [Unreleased]

### Added
- Integrated `57` additional unique icons from `MORE ICONS.zip` (`707` total unique icons, skipping `5` exact duplicates).
- Added app screenshots in `docs/screenshots/` and updated `README.md` for public presentation.

## [1.2.0] - 2026-12-25

### Changed
- Updated package identity (`applicationId` and `namespace`) to `com.thevengeance.frostbite`.
- Converted all `fb_*` icon assets from PNG to full-resolution `512×512` WebP (`quality=92`, bit-exact lossless alpha, `method=6`), reducing release APK size from `241.08 MB` to `44.70 MB` (`650` icons) / `48.74 MB` (`707` icons).

### Added
- Integrated `500` additional unique icons from Batches 03, 04, and 05 (`150` → `650` icons) after outer-canvas cleanup, bottom-right spark removal, and duplicate verification.
- Configured `app/src/main/res/raw/keep.xml` and targeted `app/proguard-rules.pro` rules to protect dynamically accessed launcher XMLs and `fb_*` drawables under R8 minification and resource shrinking.

### Fixed
- Repaired UTF-8 mojibake in UI string literals (`•`, `→`) in `HomeScreen.kt`, `SettingsScreen.kt`, and `LauncherCompatibility.kt`.

## [1.1.0] - 2026-12-22

### Added
- Added `30` FROSTBITE icons (`36` total) and integrated the official FROSTBITE adaptive launcher icon.
- Added `114` additional icons (`150` total) with expanded `appfilter.xml`, `appmap.xml`, `drawable.xml`, and `values/icon_pack.xml` mappings.

## [1.0.0] - 2026-12-22

### Added
- Initialized fresh Android project with Gradle Kotlin DSL (`9.6.0`), AGP `9.5.0`, JDK `21`, `minSdk = 26`, and `compileSdk = 37`.
- Implemented custom Frozen Glass design system, snowfall navigation bar, Home / Icons / Settings screens, and ColorOS / standard launcher compatibility integration.
