# Contributing to FROSTBITE

Thank you for your interest in FROSTBITE. This project is currently in its initial foundation phase.

## Development Setup

1. Install **JDK 21** and **Android SDK** (API 37).
2. Create a local `local.properties` file at the repository root with your `sdk.dir` path (never commit this file).
3. Verify the project builds cleanly before and after your changes:
   ```powershell
   .\gradlew.bat clean assembleDebug --no-daemon
   ```

## Repository & Security Rules

- **Never commit secrets:** Do not commit `local.properties`, keystores (`*.jks`, `*.keystore`, `*.p12`), signing properties (`keystore.properties`, `signing.properties`), API keys, or service-account JSON files.
- **No build artifacts:** Do not commit `build/`, `.gradle/`, `*.apk`, or `*.aab` files.
- **Keep dependencies minimal:** Do not add third-party, analytics, advertising, or billing SDKs without explicit project owner approval.
- **Follow architecture conventions:** Keep UI (`Composable`s) separated from state/business logic (`ViewModel` + `UiState`) using Unidirectional Data Flow (UDF).

## Commit Guidelines

- Write clear, descriptive commit messages that explain what changed and why.
- Keep commits focused and preserve a clean, buildable state at each checkpoint.
