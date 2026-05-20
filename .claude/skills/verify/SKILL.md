---
name: verify
description: Build Android debug APK and run shared tests on Android and iOS simulator targets. Use after significant changes to catch cross-platform regressions.
---

Run the following steps in order. Report failures with the relevant error output and stop on first failure.

1. Build Android debug APK:
   ```
   ./gradlew :androidApp:assembleDebug
   ```

2. Run shared Android host tests:
   ```
   ./gradlew :shared:testAndroidHostTest
   ```

3. Run shared iOS simulator tests:
   ```
   ./gradlew :shared:iosSimulatorArm64Test
   ```

After all steps pass, report: what was built and tested, and elapsed time for each step.

If `iosSimulatorArm64Test` fails due to a missing Xcode toolchain (not a test failure), mark iOS tests as skipped and note the reason rather than treating it as a build failure.
