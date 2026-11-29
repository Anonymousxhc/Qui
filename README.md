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
2. Copy `WORKFLOW_BUILD.yml` to `.github/workflows/build.yml` in the repo (the
   token used for the initial upload lacked GitHub's `workflow` scope, so the
   workflow file could not be committed directly). After that, the workflow runs
   on every push and on manual dispatch (`Run workflow`).
3. Download the `CET-Quiz-Native-APK` artifact and install the debug APK.

## Build locally

```bash
./gradlew --no-daemon assembleDebug
# APK: app/build/outputs/apk/debug/app-debug.apk
```

Requires JDK 17 and Android SDK platform 35.

## Notes

- minSdk 29 (RenderEffect/blur needs Android 10+; refraction is strongest on Android 13+).
- Debug build is unsigned-with-debug-key, suitable for sideloading.
