# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project

ProofIt is a Kotlin Multiplatform (KMP) bread-baking timer app targeting Android and iOS via Compose Multiplatform. It replaces the native Alarm/Timer app with multi-timer management, labeled timers, intuitive duration entry, and local persistence.

## Module Structure

- `shared/` — all shared Kotlin + Compose Multiplatform UI and business logic
  - `src/commonMain/` — platform-agnostic code (timers, UI, domain logic)
  - `src/androidMain/` — Android-specific implementations
  - `src/iosMain/` — iOS-specific implementations
- `androidApp/` — thin Android wrapper; entry point is `MainActivity`
- `iosApp/` — Xcode project; entry point is `iOSApp.swift` wrapping `MainViewController`

## Build Commands

```bash
# Android debug APK
./gradlew :androidApp:assembleDebug

# Shared tests (Android host)
./gradlew :shared:testAndroidHostTest

# Shared tests (iOS simulator)
./gradlew :shared:iosSimulatorArm64Test
```

Always use `./gradlew` — never the system `gradle` binary. iOS builds require Xcode; open `iosApp/` in Xcode to build/run on device or simulator.

```bash
# Format all Kotlin files
./gradlew ktlintFormat

# Check without formatting
./gradlew ktlintCheck
```

## Architecture

**State management**: MVI / Unidirectional Data Flow. Each feature has:
- `Intent` — sealed class of user actions
- `State` — immutable data class representing current UI state
- `Reducer` — pure function `(State, Intent) → State`

**Persistence**: Room 2.7+ (KMP-compatible). Timer definitions persist on-device until explicitly deleted by the user. All data access goes through the `shared` module.

**Timer independence**: Each active timer must update independently at the UI layer — timers started at different times must not roll over to the next second simultaneously. Each timer gets its own `CoroutineScope` or `LaunchedEffect`; do not use a shared tick loop.

## Conventions

- All business logic and Compose UI lives in `shared/src/commonMain/`. Platform-specific code only when the platform uniquely requires it.
- Compose resources are generated into `shared/build/generated/` (gitignored) — do not edit generated files.
- Dependency versions are managed centrally in `gradle/libs.versions.toml`. Add new deps there, not inline in build files.
- `kotlin.code.style=official` — follow standard Kotlin coding conventions.
- Min SDK: 24 (Android 7.0). Target/Compile SDK: 36. JVM target: 11.
- Feature flags: `enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")` is active — use type-safe project references.
