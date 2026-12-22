# FROSTBITE Architecture Overview

## Current Structure

FROSTBITE currently uses a single `:app` module organized around **MVVM (Model-View-ViewModel)** and **Unidirectional Data Flow (UDF)**:

- **`MainActivity`** (`app/src/main/java/com/frostbite/app/MainActivity.kt`)
  - Single-activity entry point enabling edge-to-edge rendering and hosting `FrostbiteTheme` and `HomeRoute`.
- **`ui/theme/`** (`Theme.kt`, `Type.kt`)
  - Material 3 theme configuration (currently a temporary dark color scheme).
- **`ui/home/`** (`HomeRoute` / `HomeScreen`, `HomeViewModel`, `HomeUiState`)
  - `HomeUiState`: Immutable state data class representing the screen state.
  - `HomeViewModel`: Holds a `MutableStateFlow<HomeUiState>` and exposes an immutable `StateFlow<HomeUiState>`.
  - `HomeRoute`: Stateful composable connecting `HomeViewModel` to `HomeScreen`.
  - `HomeScreen`: Stateless Material 3 composable rendering the UI from `HomeUiState`.

## Scaling Principles

As features are added in future milestones:
- Keep state immutable and driven downward from `ViewModel` to stateless composables.
- Separate domain models/use cases and data repositories from UI packages (`domain/`, `data/`, `ui/`).
- Extract `:core:*` or `:feature:*` Gradle modules only when module boundaries provide clear build or ownership benefits—avoiding premature complexity.
- Manage all library and plugin versions centrally in `gradle/libs.versions.toml`.
