<div align="center">
  <img src="screenshots/icon-512.png" alt="akiHz app icon" width="160">

  <h1><strong>akiHz</strong></h1>

  <h3>Android refresh-rate controls and FPS monitoring (FOSS)</h3>

  <p><strong>akiHz</strong> (pronounced "akiHertz") is an open-source Android app for switching display refresh rates and monitoring app FPS. Works with <a href="https://shizuku.rikka.app/">Shizuku</a> (no root required) or root access.</p>

<p>
  <a href="LICENSE"><img src="https://img.shields.io/badge/License-MIT-blue.svg" alt="License: MIT"></a>
  <a href="app/build.gradle.kts"><img src="https://img.shields.io/badge/Android-11%2B-green.svg" alt="Android 11+"></a>
  <a href="https://github.com/anlaki-py/akihz/releases/latest"><img src="https://img.shields.io/github/v/release/anlaki-py/akihz?label=release" alt="Latest release"></a>
  <a href="https://github.com/anlaki-py/akihz/releases"><img src="https://img.shields.io/github/downloads/anlaki-py/akihz/total?label=downloads" alt="Downloads"></a>
  <a href="https://github.com/anlaki-py/akihz/commits"><img src="https://img.shields.io/github/last-commit/anlaki-py/akihz" alt="Last commit"></a>
  <a href="https://ko-fi.com/unluky"><img src="https://img.shields.io/badge/Ko--fi-F16061?logo=ko-fi&logoColor=white" alt="Ko-fi"></a>
  <a href="https://shizuku.rikka.app/"><img src="https://img.shields.io/badge/Shizuku-or%20Root-orange" alt="Shizuku or Root"></a>
</p>

</div>

---

## Download and requirements

Download akiHz only from [GitHub Releases](https://github.com/anlaki-py/akihz/releases/latest) or [akihz.anlaki.dev](https://akihz.anlaki.dev/). Third-party stores and mirrors are unofficial.

- **APK:** Pick `arm64-v8a` for most modern phones, or `universal` if you are unsure.
- **Android:** 11 or newer (API 30+).
- **Access:** [Shizuku](https://shizuku.rikka.app/) running and authorized, or root access.
- **Display:** A screen that supports more than one refresh rate for rate switching.

See [CHANGELOG.md](CHANGELOG.md) for release history, [SECURITY.md](SECURITY.md) for APK verification, and [PRIVACY.md](PRIVACY.md) for privacy details.

## Screenshots

| Home | Settings |
|:---:|:---:|
| ![Home screen](screenshots/home.png) | ![Settings screen](screenshots/settings.png) |

| FPS overlay | Quick Settings tiles |
|:---:|:---:|
| ![FPS overlay](screenshots/fps_overlay.png) | ![Quick Settings tiles](screenshots/quick_settings_tiles.png) |

## Features

- Switch refresh rates from Home or a Quick Settings tile, with per-rate tile selection.
- Floating FPS counter and optional graph powered by SurfaceFlinger TimeStats ([technical notes](https://gist.github.com/anlaki-py/d9c8cf06cd54149d522adb8e665bfbd0)).
- Material 3 themes, dynamic wallpaper colors, AMOLED dark mode, custom fonts, and overlay styling.
- In-app updater with stable and beta channels and SHA-256 verification.
- OEM overrides and custom refresh-rate keys for devices where auto-detection misses.

## Quick start

1. Start [Shizuku](https://shizuku.rikka.app/) (or switch to root under **Settings → Access method**).
2. Open akiHz and grant Shizuku/root, notification, and overlay permissions when asked.
3. Pick a refresh rate on Home, or tap the tile buttons beside rates to choose what the Quick Settings tile cycles through.
4. Start the FPS counter from **Settings → FPS Monitor** or the **FPS Monitor** Quick Settings tile.
5. If your phone does not switch rates, try **Settings → Refresh rate → OEM override**.

## Build

```bash
./gradlew :app:packageDebugUniversalApk
```

Output: `app/build/outputs/apk_from_bundle/debug/app-debug-universal.apk`.

## Disclaimer and license

This is a personal app I built for my own Xiaomi phone. Other manufacturers are supported on paper, not tested or guaranteed.

It is provided as is, with no support, warranty, or promise of updates. Do not open issues for bug reports, device support, or feature requests. Fork the repo if you want to fix or change something yourself. [Ko-fi](https://ko-fi.com/unluky) donations help keep maintenance going, but do not buy support.

Licensed under [MIT](LICENSE). More projects at [anlaki.dev](https://anlaki.dev/).
