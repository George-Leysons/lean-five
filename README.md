# Lean Five Trainer

A phone-first workout planner and tracker: five 30-minute dumbbell sessions (push, pull, full body), a workout builder, walk log, intermittent-fasting timer, plant-based meal guide and progress charts.

## Two ways to use it

- **Web app** (GitHub Pages): open the site in Chrome on Android and choose **Install app**. Your log is stored on your device.
- **Android app** (adds notifications): a live fasting timer in the notification drop-down, workout reminders, fast-complete and eating-window alerts. Download `LeanFive.apk` from the [latest release](https://github.com/George-Leysons/lean-five/releases/latest) on your phone and install it.

## How it's built

- `index.html` is the whole app (plus `manifest.webmanifest`, `sw.js` and icons). GitHub Pages serves the repo root.
- `android/` is a [Capacitor](https://capacitorjs.com) project that wraps the same `index.html`. `FastTimerPlugin.java` posts the ongoing fasting notification; `@capacitor/local-notifications` schedules reminders.
- Every push to `main` runs `.github/workflows/android.yml`, which builds the APK and publishes it as the latest release.
- `android/app/lean-five-debug.keystore` is a **test-only** signing key (password `android`) so each build installs over the last. A Play Store release needs a separate, private upload key.

Local build: `npm ci && npm run sync`, then open `android/` in Android Studio.
