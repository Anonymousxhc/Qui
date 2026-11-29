# CET Quiz — Native Android (Liquid Glass)

Jetpack Compose quiz app using the same liquid-glass / refraction implementation
as the referenced `qcom-band-menu` floating bottom bar:

- `ui/component/FloatingBottomBar.kt` — adapted from the reference (3-layer glass
  bar, blur + vibrancy + lens/chromatic refraction, draggable selector pill,
  haptic feedback, damped spring animation).
- `ui/component/animation/*` — the reference damped drag animation and gesture
  inspector, unchanged apart from the package name.
- `ui/Glass.kt` — applies the same `drawBackdrop` effects to every card in the
  app, plus an animated colour-blob background that feeds the backdrop layer.
- 4 tabs: **टेस्ट / क्विज़ / रिज़ल्ट / जानकारी**, with the same selector behaviour
  as Network / Bands / Cell Lock / Info in the reference.

All **121 tests / 12,079 questions** are bundled in `app/src/main/assets/quiz_data.json`.
Works fully offline.

## Build with GitHub Actions

1. Push this folder to a GitHub repository.
2. The workflow `.github/workflows/build.yml` runs on every push and on manual
   dispatch (`Run workflow`). (`WORKFLOW_BUILD.yml` at the repo root is a copy
   kept for reference.)
3. Download the `CET-Quiz-Native-APK` artifact and install the debug APK.

## Build locally

```bash
./gradlew --no-daemon assembleDebug
# APK: app/build/outputs/apk/debug/app-debug.apk
```

Requires JDK 17, Gradle 9.6.1 and Android SDK platform 37.0. Uses the same AGP 9.3.1 / Kotlin 2.4.10 / Compose 2026 / backdrop 2.x stack as the QBM reference.

## Notes

- minSdk 29; full chromatic refraction is strongest on Android 13+. Toggle it in the Info tab if needed.
- Debug build is unsigned-with-debug-key, suitable for sideloading.
