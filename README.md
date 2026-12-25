<p align="center">
  <img src="app/src/main/res/drawable-nodpi/ic_launcher_fg.png" width="132" alt="FROSTBITE Launcher Icon" />
</p>

<h1 align="center">FROSTBITE</h1>

<p align="center">
  <strong>Same winter. Same glass. Different frozen identities.</strong>
</p>

<p align="center">
  A dark obsidian frosted-glass Android icon pack built natively with Kotlin, Jetpack Compose, and Material 3.
</p>

<p align="center">
  <img alt="Platform" src="https://img.shields.io/badge/Platform-Android%208.0%2B%20(API%2026–37)-0B1119?style=flat-square&logo=android&logoColor=B9DDF8" />
  <img alt="Icons" src="https://img.shields.io/badge/Icons-707%20Approved%20Artworks-0B1119?style=flat-square" />
  <img alt="Version" src="https://img.shields.io/badge/Version-1.2.0%20(3)-0B1119?style=flat-square" />
  <img alt="Price" src="https://img.shields.io/badge/Price-Free%20%E2%80%A2%20No%20Ads-0B1119?style=flat-square" />
  <img alt="Package" src="https://img.shields.io/badge/ID-com.thevengeance.frostbite-141E2A?style=flat-square" />
</p>

---

## Screenshots

<p align="center">
  <img src="docs/screenshots/home.png" width="18%" alt="FROSTBITE Home Screen" />
  <img src="docs/screenshots/icons.png" width="18%" alt="FROSTBITE Icons Gallery" />
  <img src="docs/screenshots/icons_grid.png" width="18%" alt="FROSTBITE Icons Grid Scrolled" />
  <img src="docs/screenshots/icon_preview.png" width="18%" alt="FROSTBITE Icon Preview Dialog" />
  <img src="docs/screenshots/settings.png" width="18%" alt="FROSTBITE Settings Screen" />
</p>

| Home | Icons | Scrolled Grid | Preview Dialog | Settings |
| :---: | :---: | :---: | :---: | :---: |
| Hero glass card, `707` icon count, launcher status & quick apply guide | Live search, category chips & 3-column lazy grid | Seamless browsing across all `707` icons | High-res `132.dp` icon inspection & component info | Version info, Reduced Motion toggle & launcher detection |

---

## Highlights

- **707 Unique Frozen-Glass Icons** — Every icon is crafted in a cohesive deep-obsidian rounded-square glass material with crystalline logos, corner frost dendrites, transparent outer edges, and zero duplicate artworks.
- **Custom Frozen Glass UI System** — Built on Material 3 as the technical foundation with custom design tokens (`Obsidian`, `Deep Ice`, `Glass Surface`, `Ice Blue`, `Frost Silver`, `Muted Ice`, `Crystal White`), beveled `FrostGlassCard` surfaces, and corner frost dendrite overlays.
- **Live Snowfall Accumulation Navigation Bar** — Lightweight Jetpack Compose `Canvas` snowfall above the bottom navigation bar (`Home` | `Icons` | `Settings`) that gently settles along the upper edge and respects Android reduced-motion settings (plus an in-app override in Settings).
- **Standards-Based Launcher Integration** — Ships `appfilter.xml`, `appmap.xml`, `drawable.xml`, `icon_pack.xml`, and `array/icon_pack` in both `res/` and `assets/`, along with standard launcher discovery intent filters (ADW, Nova, Apex, Smart Launcher, Atom) and clear ColorOS / OxygenOS manual-apply guidance.
- **Lightweight Optimized Builds** — All `707` icons are encoded at full `512×512` resolution in WebP (`quality=92`, bit-exact lossless alpha, `method=6`) alongside R8 code shrinking, obfuscation, and resource shrinking (`proguard-android-optimize.txt` + `res/raw/keep.xml`).
- **Completely Free & Privacy-First** — Zero ads, zero billing, zero analytics, and zero unnecessary permissions (only `<queries>` entries for launcher detection on Android 11+).

---

## Size & Performance Optimization

| Metric | Unoptimized PNG Build (`650` icons) | Optimized WebP Build (`707` icons) |
| :--- | ---: | ---: |
| **Release APK (unsigned)** | `241.08 MB` | **`48.74 MB`** (`51,102,914` B) |
| **Release AAB (Play Bundle)** | `242.46 MB` | **`50.50 MB`** (`52,947,910` B) |
| **Icon Assets Inside APK** | `239.71 MB` (`650` PNGs) | **`46.89 MB`** (`707` WebPs @ `512×512`) |
| **Alpha Channel Fidelity** | Exact | **100% Bit-Exact Lossless Alpha** |
| **R8 DEX Size** | `1.95 MB` | `1.95 MB` (minified & obfuscated) |

> **Why WebP @ `512×512`?** Intricate frost crystal textures compress poorly in PNG (~`396 KB`/icon). Full-resolution `512×512` WebP with lossless alpha keeps icons razor-sharp even in the `132.dp` preview dialog on high-DPI displays while cutting total app size by **~80%**.

---

## Launcher Compatibility

| Launcher | Support | Notes |
| :--- | :--- | :--- |
| **Nova / Lawnchair / Smart / Action / Niagara** | Full `appfilter.xml` | Supports standard icon-pack discovery intents and picker |
| **ColorOS 17 / OxygenOS / OPPO Launcher** | `appfilter.xml` (Manual) | Apply via **Settings → Wallpaper & style → Icons → Custom → FROSTBITE**. Disable *Match wallpaper colors* if system dark circular icons override custom packs |
| **Pixel Launcher (Stock)** | Monochrome Layer Only | Does not natively support third-party `appfilter.xml` icon packs |

> Entries whose Android package/activity could not yet be verified on-device are honestly marked as `Pending package verification` in the catalog rather than guessing invalid component names.

---

## Tech Stack

- **Language:** Kotlin (AGP `9.5.0` built-in Kotlin, Compose Compiler `2.2.21`)
- **UI Framework:** Jetpack Compose (BOM `2026.08.00`) + Material 3
- **Architecture:** MVVM + Unidirectional Data Flow (UDF) with lifecycle-aware `StateFlow` collection
- **Build System:** Gradle `9.6.0` Kotlin DSL + `gradle/libs.versions.toml` version catalog
- **JDK & SDK:** JDK `21`, `minSdk = 26`, `compileSdk = 37`, `targetSdk = 37`
- **Application ID / Namespace:** `com.thevengeance.frostbite` (debug builds add `.debug` suffix)
- **Optimization:** R8 (`isMinifyEnabled = true`), resource shrinking (`isShrinkResources = true`), `proguard-android-optimize.txt`, and `res/raw/keep.xml` protecting dynamically queried launcher resources

---

## Project Structure

```text
FROSTBITE/
├── app/
│   ├── build.gradle.kts
│   ├── proguard-rules.pro
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── assets/                    # appfilter.xml, appmap.xml, drawable.xml
│       ├── java/com/thevengeance/frostbite/
│       │   ├── MainActivity.kt
│       │   ├── data/                  # FrostIconCatalog.kt (707 entries)
│       │   ├── iconpack/              # LauncherCompatibility.kt
│       │   └── ui/
│       │       ├── animations/        # SnowfallState, ReducedMotion, FrostReveal
│       │       ├── components/        # FrostBackground, FrostGlassCard, FrostNavigationBar, controls
│       │       ├── decorations/       # FrostDendrites
│       │       ├── home/              # Home screen & ViewModel
│       │       ├── icons/             # Icons gallery, search, filter, preview dialog & ViewModel
│       │       ├── navigation/        # FrostAppShell (SaveableStateHolder 3-tab shell)
│       │       ├── settings/          # Settings screen & ViewModel
│       │       └── theme/             # Colors, Typography, Shapes, Spacing, Glass & Motion tokens
│       └── res/
│           ├── drawable-nodpi/        # 707 fb_*.webp icons + ic_launcher_fg.png
│           ├── mipmap-*/              # Adaptive & legacy launcher icons
│           ├── raw/keep.xml           # Resource shrinker protection for launcher XMLs & fb_*
│           ├── values/                # strings.xml, themes.xml, icon_pack.xml
│           └── xml/                   # appfilter.xml, appmap.xml, drawable.xml, icon_pack.xml
├── docs/
│   ├── screenshots/                   # App screenshots used in this README
│   ├── ARCHITECTURE.md
│   └── RELEASE_AND_VERSIONING.md
├── gradle/
│   ├── libs.versions.toml
│   └── wrapper/
├── CHANGELOG.md
├── CONTRIBUTING.md
├── LICENSE
├── build.gradle.kts
├── gradle.properties
└── settings.gradle.kts
```

---

## Build Instructions

### Prerequisites

- **JDK 21** (`JAVA_HOME` pointing to JDK 21)
- **Android SDK** with Platform API **37** installed
- A gitignored `local.properties` file in the project root:
  ```properties
  sdk.dir=C\:\\Users\\<user>\\AppData\\Local\\Android\\Sdk
  ```

### Build Debug APK

```powershell
.\gradlew.bat clean assembleDebug --no-daemon
```

Output: `app/build/outputs/apk/debug/app-debug.apk`

### Build Optimized Release APK & AAB

```powershell
.\gradlew.bat clean assembleRelease bundleRelease --no-daemon
```

Outputs:
- `app/build/outputs/apk/release/app-release-unsigned.apk` *(sign with your own private release keystore before installing or distributing)*
- `app/build/outputs/bundle/release/app-release.aab` *(for Google Play upload)*

> **Security Note:** Never commit signing keystores, passwords, API keys, or `local.properties`. Raw source icon archives are kept locally and excluded via `.gitignore`.

---

## Documentation

- [Architecture Overview](docs/ARCHITECTURE.md)
- [Release & Versioning](docs/RELEASE_AND_VERSIONING.md)
- [Contributing Guidelines](CONTRIBUTING.md)
- [Changelog](CHANGELOG.md)
- [License Notice](LICENSE) *(license selection pending project owner approval)*
