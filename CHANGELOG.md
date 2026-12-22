# Changelog

All notable changes to **FROSTBITE** will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [Unreleased]

- Added Play Store and GitHub repository readiness configuration (`debug` / `release` build type separation, hardened `.gitignore`, and project documentation).

## [1.0.0] - 2026-12-22

### Added
- Initialized fresh Android project (`com.frostbite.app`) with Gradle Kotlin DSL (`9.6.0`), AGP `9.5.0`, JDK `21`, `minSdk = 26`, and `compileSdk = 37`.
- Configured `gradle/libs.versions.toml` version catalog with Jetpack Compose BOM `2026.08.00` and Material 3.
- Implemented minimal single-activity Compose foundation (`MainActivity`, `FrostbiteTheme`, `HomeRoute`, `HomeScreen`, `HomeViewModel`, `HomeUiState`) displaying a temporary dark interface with `FROSTBITE`.
