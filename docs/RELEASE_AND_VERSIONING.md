# Release & Versioning Policy

This document describes how FROSTBITE manages versioning, build configurations, and future Google Play Store readiness. **No release build or Play Store publication is configured or authorized at this stage.**

## Application Identity

- **Permanent Application ID:** `com.frostbite.app`
- **Namespace:** `com.frostbite.app`
- **Debug Builds:** Use `applicationIdSuffix = ".debug"` (`com.frostbite.app.debug`) and `versionNameSuffix = "-debug"` so debug builds can coexist with future release installs.

## Versioning

- **`versionCode`:** Monotonically increasing positive integer (`1`, `2`, `3`, ...) required by Google Play for every uploaded release.
- **`versionName`:** Human-readable Semantic Versioning string (`MAJOR.MINOR.PATCH`, currently `1.0.0`).

## Build Types

Configured in `app/build.gradle.kts`:

- **`debug`**
  - Minification disabled (`isMinifyEnabled = false`)
  - Uses `.debug` application ID suffix and `-debug` version suffix
- **`release`**
  - R8 code shrinking and obfuscation enabled (`isMinifyEnabled = true`)
  - Resource shrinking enabled (`isShrinkResources = true`)
  - Uses `proguard-android-optimize.txt` + `app/proguard-rules.pro`

## Android App Bundle (AAB) Support

AGP natively supports generating Android App Bundles via:

```powershell
.\gradlew.bat :app:bundleRelease --no-daemon
```

*(Do not run or distribute release bundles until signing and release approval are explicitly authorized by the project owner.)*

## Signing & Credential Security

- Release keystores (`*.jks`, `*.keystore`, `*.p12`) and credential files (`keystore.properties`, `signing.properties`, `secrets.properties`) are excluded in `.gitignore` and **must never** be committed to Git.
- Passwords, key aliases, and private keys **must never** be hardcoded in `build.gradle.kts` or any tracked file.
- When Play Store distribution is authorized, release signing should read credentials from an untracked external file (such as `keystore.properties` outside version control) or secure environment variables.
