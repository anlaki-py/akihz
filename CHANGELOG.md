# Changelog

All notable changes to akiHz are documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/).
Versions before `0.0.31` are reconstructed from the Git history.

## [Unreleased]

### Added

- Show the app version next to the akiHz title on the Home screen.

### Changed

- Ask for notification permission only when enabling Keep alive notification, FPS Monitor, or automatic update checks instead of on first launch.
- Disable Keep alive notification by default on fresh installs.
- Move Show debug info to the About page.

### Fixed

- Resume updates after granting install permission.
- Download and install updates from Settings with notifications off.
- Find the latest stable update even after many beta releases.

## [0.0.58] - 2026-12-18

### Fixed

- Fixed an infinite loading screen on startup when Shizuku is not installed, not running, or denied permission. The home screen now shows the exact Shizuku status with direct buttons to get or open Shizuku, check again, or use root.

## [0.0.57] - 2026-12-15

### Added

- Added security and privacy policies and an official download warning.

### Changed

- Moved About into its own page with an interactive app icon, system details, and project links.
- Updated all top bar back buttons to use the new rounded chevron style.
- Updated Compose BOM to 2026.12.00 and switched Material 3 from 1.5.0-beta01 to stable 1.5.0.

## [0.0.56] - 2026-12-13

### Changed

- FPS monitoring reconnects automatically after losing its Shizuku connection.
- Tap the version row once to open release notes; hold it to unlock Debug options.
- Animated "Show debug info" in Diagnostics so it expands and collapses smoothly.
- Predictive back from Settings previews and returns to Home, and predictive back from Home returns to your launcher.

## [0.0.55] - 2026-11-07

### Added

- Added root access as an alternative to Shizuku.
- Added an access method selector in Settings.

### Changed

- Moved the access method selector to the bottom of Settings, below About.
- Added a key icon to the access method option.
- Skip background cleanup when disconnected to avoid repeated error logs.

## [0.0.54] - 2026-11-02

### Added

- Added liquid glass navigation, with background and pill controls in Theme.
- Added a live glass preview, JSON preset import, and preset sharing.

### Changed

- Navbar glass bends the icons and labels beneath its moving edges.
- Navbar icons and text pick black or white to contrast with the glass.
- Navbar glass uses a smooth blur and color fade, without a press highlight.
- Glass defaults to shades of gray, with controls for color and text distortion.
- The selected glass preset is the default on supported devices.
- Updated the default glass preset with color, stronger refraction, and automatic text contrast.
- Moved all liquid glass controls into Theme settings.
- Added icons to the liquid glass and font options in Theme.
- Rounded scrolling content below page headers and matched header backgrounds to each page.
- Corrected the Home background so empty areas show the page color.

## [0.0.53] - 2026-10-29

### Added

- Added an optional FPS graph with adjustable history, width, and height.
- Added a pill-only default font, compact spacing, decimals, shadow, and corner controls.

### Changed

- Redesigned the FPS pill and menu to follow the app theme, with clearer digits and no dropdown arrow.
- FPS settings in the app and pill menu now share the same controls and stay in sync.
- Updated the screenshots and README image links.

## [0.0.52] - 2026-10-29

### Changed

- FPS and refresh-rate tiles use centered text that follows the font setting.
- Status bar and notification icons use a larger, centered bunny.

## [0.0.51] - 2026-10-28

### Added

- Added Cute Dino titles and Soft Core descriptions, enabled together by default.
- Added a Theme switch to restore the default fonts everywhere.
- Hold the version number to read release notes and the full changelog offline.
- Hold a tile button beside a refresh rate to see what it does.
- Added error logs with warnings, crashes, and Android process exit details.
- Copy or share debug reports from the error logs page.
- Added back gestures that preview the previous page.
- Added a Material app icon that follows wallpaper colors, enabled by default.

### Changed

- Refresh-rate tile digits follow the font setting and use centered visible edges.
- Shortened descriptions across the app.
- Moved FPS monitoring below Appearance and the font option to the bottom of Theme.
- Added a sliding, bouncing selection pill for Home and Settings.
- Back previews follow your swipe with less zoom.
- Removed background blur and its theme setting.
- Updated the app screenshots.

### Fixed

- Fixed theme switching closing the app by updating its icon after you leave.
- Fixed Theme and Keep alive switches getting stuck after a tap.

## [0.0.50] - 2026-10-26

### Added

- Added theme color schemes, dynamic wallpaper colors, and custom theme editing.

### Changed

- Updated the app icon.

### Fixed

- Fixed color-mode buttons on narrow screens and Android Back navigation in theme pages.
- Fixed navigation icons jumping when switching between Home and Settings.
- Fixed Home refresh-rate controls staying disconnected until the Quick Settings tile was used.

## [0.0.49] - 2026-10-25

### Changed

- Every screen now uses the Material 3 Expressive design, with new motion, large titles that shrink as you scroll, and buttons that change shape when you press them.
- The home screen keeps every refresh rate in one list. Tap a rate to apply it, or use the large toggle beside it to choose which rates the Quick Settings tile cycles through.
- The home rate buttons and tile toggles sit in two groups with round outer corners, so they read as one control.
- Settings rows are separate cards with small gaps, and tapping anywhere on a switch row works.
- The theme picker is a connected button row that stays open while you compare modes.
- The floating navigation bar follows the app's motion and reads correctly with TalkBack.
- AMOLED mode uses true black behind the page, so the setting cards stay visible.
- Long-pressing the FPS Monitor tile opens the FPS monitor settings.

### Fixed

- Small issues in refresh rate switching, Quick Settings tile selection, and settings behavior.

## [0.0.48] - 2026-10-20

### Dependencies

- Updated Kotlin from 2.1.0 to 2.4.21.
- Updated Android Gradle Plugin from 8.13.0 to 9.4.1.
- Updated Gradle from 9.0.0 to 9.8.2.
- Updated Compose BOM from 2026.06.00 to 2026.09.00.
- Updated core-ktx from 1.15.0 to 1.19.1.
- Updated Hilt from 2.57.1 to 2.60.1.
- Updated compileSdk to 37 for the new Compose and core libraries.

### Changed

- Play Store description now covers the FPS monitor, tile rate selection, and every supported manufacturer.
- Backups now skip crash logs and debug output.
- The FPS Monitor page updates as soon as the service starts or stops.
- The keep-alive switch tells you when Android blocks the background service.

### Fixed

- The FPS notification now opens FPS Monitor instead of the debug page.
- Notifications no longer open the wrong screen or lose their action after another notification updates.
- FPS Monitor no longer shows as running after the service stops.
- Starting and stopping FPS Monitor no longer blocks the app's main thread.

## [0.0.47] - 2026-09-19

### Changed

- Rebuilt the FPS floating overlay to match the rest of the app. It looks and works the same.
- Dragging the FPS pill is smooth now. Live readings pause while you move it and catch up when you let go.

### Fixed

- Fixed the FPS monitor and refresh controls doing nothing after updating. The background helper now restarts with the new version.

## [0.0.46] - 2026-09-10

### Added

- Added FPS pill styling in Settings: opacity, pill color, round or rectangle shape with a corner radius slider, outline toggle, and an option to hide the FPS label.
- The pill options panel now has opacity and FPS label controls next to the size slider.

### Changed

- The overlay shows 0.0 FPS instead of Idle / no data when the screen is static.
- Changing overlay looks while monitoring is stopped leaves monitoring stopped.
- The pill background now fits the reading instead of staying stretched after longer status text.

## [0.0.45] - 2026-09-03

### Added

- Added FPS Monitor in Settings with a floating overlay that shows real time FPS and a Quick Settings tile labeled FPS. You can drag the pill to move it and tap it to open its options.
- The app now asks for notification permission once after you install it.

### Changed

- Home buttons now have more distinct shapes when resting, pressed, or selected.

### Fixed

- Fixed the Quick Settings tile sometimes flickering or showing the wrong icon.
- Fixed the FPS overlay sometimes not showing and the FPS tile icon looking the same as the refresh rate tile in the picker.
- Fixed the back button on the FPS Monitor page so it goes back instead of closing the app.
- Fixed the FPS Monitor controls so the layer option is only in the overlay.

## [0.0.44] - 2026-08-31

### Added

- Added a toggle in Settings > Background to enable or disable the keep-alive foreground notification (enabled by default).

### Changed

- Reorganized Settings into balanced semantic groups: Appearance, Background, Refresh rate, Updates, About, Diagnostics, and Developer, replacing the oversized Advanced card and promoting Updates from inside About to its own top-level section.
- Simplified custom refresh-rate keys to manual refresh_rate selection with Material 3 groups, scanning only refresh_rate keys and removing the guided snapshots flow.

### Fixed

- Fixed Quick Settings tile to keep title `akiHz` static and show rate/status in subtitle (no title change), matching ShizuWall's pattern where `Firewall` stays static and `is on/off` is state-driven — was incorrectly swapping title to `Hz`.

## [0.0.43] - 2026-08-28

### Added

- Added a Performance screen to see how the app is doing.
- Added a Crash logs screen to view and share problems.
- Added a simple ADB helper to check the app without tapping the screen.

### Fixed

- Fixed the app using too much memory in the background.
- Fixed crashes when opening the debug screens.

### Changed

- Improved how the app is built and released.

## [0.0.42] - 2026-08-14

### Fixed

- Kept the Home screen's selected refresh rate synchronized with successful
  changes made from the Quick Settings tile.

### Added

- Added per-rate Home screen toggles for choosing which refresh rates the
  Quick Settings tile cycles through.

## [0.0.41] - 2026-08-12

### Added

- Added a friendly first-run project notice that users acknowledge before
  akiHz starts Shizuku setup or its background service.
- Added the developer name and profile to machine-readable release metadata.

## [0.0.40] - 2026-08-12

### Changed

- Made GitHub releases use the matching section of this changelog as their
  release notes instead of GitHub-generated commit summaries.
- Made release publication stop when the expected changelog section is missing
  or empty, preventing releases with incorrect notes.
- Added the matching changelog notes to machine-readable release metadata.
- Split lint and unit tests into a dedicated CI workflow, while making signed
  GitHub releases manual-only so ordinary pushes do not publish new versions.

## [0.0.39] - 2026-08-12

### Added

- Added automatic GitHub update checks using battery-conscious WorkManager
  scheduling, with daily, three-day, weekly, and disabled frequency options.
- Added deduplicated update-available notifications that open the existing secure
  in-app download flow.

The changelog entry for version `0.0.38` was intentionally skipped.

## [0.0.37] - 2026-08-12

### Added

- Added upstream Fastlane store metadata with the app icon, descriptions, and
  light and dark screenshots for app catalogs and alternative stores.
- Added a repository social-preview image and moved download, requirements,
  and supported Android version details near the top of the README.
- Added canonical project and release links, release date, Shizuku dependency,
  direct APK URLs, and the APK signing-certificate fingerprint to generated
  release metadata.

### Changed

- Documented the universal-only Gradle task used for debug APK builds.

### Fixed

- Made release signing-certificate extraction support both current `V2 Signer`
  and older `Signer #1` output formats from Android's `apksigner` tool.

## [0.0.36] - 2026-08-11

### Added

- Added persistent Debug options, unlocked by tapping the version row six
  times, with an organized category page for Home screen tuning.
- Added controls for refresh-rate text size, button height, width, spacing,
  and resting, selected, and pressed Material 3 Expressive corner shapes.
- Added a reusable page surface and directional slide-and-fade transitions for
  settings detail pages, debug categories, and floating navigation visibility.
- Added a unit-test job to the release workflow and regression coverage for
  update verification, custom-profile drafts, candidate detection, and
  settings snapshot retention.

### Changed

- Restored large, centered Home refresh-rate buttons with 44sp labels and a
  160dp default height while keeping oversized layouts scrollable.
- Made custom refresh-rate profile edits save asynchronously and flush before
  tests, activation changes, or navigation.
- Compacted custom-key snapshots into one baseline plus bounded per-rate
  differences, and improved candidate inference from those snapshots.
- Moved update status checks and APK digest verification off the main thread
  and cached repeated verification results for the same download.

### Fixed

- Kept Debug options unlocked across app launches and made its controls
  readable in pitch-black AMOLED mode.
- Preserved the latest custom-profile draft when leaving the editor and
  prevented edited profiles from retaining stale tested or enabled state.
- Prevented redundant APK verification work during update installation.

## [0.0.35] - 2026-08-11

### Added

- Restored the foreground keep-alive service so Quick Settings refresh-rate
  controls remain ready while the app is closed.
- Added an Advanced settings shortcut that requests an Android battery-
  optimization exemption, with a fallback to the system optimization list.

### Fixed

- Made Pitch-black AMOLED mode use true `#000000` for every Material surface
  role instead of near-black container colors.

## [0.0.34] - 2026-07-29

### Added

- Added custom refresh-rate key profiles for devices that are not covered by
  the built-in OEM strategies.
- Added an in-app update system with stable and prerelease channels,
  ABI-specific APK selection, Android Download Manager integration, and
  install-ready notifications.
- Added persistent update recovery across activity and process recreation.
- Added SHA-256 verification before handing downloaded APKs to Android's
  package installer.
- Added unit tests for update availability, release asset selection, digest
  validation, and shared Shizuku connection ownership.

### Changed

- Replaced hardcoded refresh-rate tile PNGs with dynamically generated numeric
  icons that support any detected refresh rate.
- Made Shizuku user-service connections shared and independently owned by the
  app activity and Quick Settings tile.
- Made Shizuku component resolution use the runtime application ID so debug
  and release variants bind correctly.
- Simplified the About section and replaced browser-based update links with
  the in-app updater.

### Removed

- Removed watchdog mode, its foreground service, boot receiver, battery
  optimization controls, permissions, settings, and documentation.
- Removed the website entry and obsolete refresh-rate PNG assets.

### Fixed

- Preserved update downloads and installation prompts when akiHz is not open.
- Prevented prerelease builds from offering destructive downgrades when the
  latest stable release has a lower version code.
- Prevented one app component from disconnecting a Shizuku service still used
  by another component.

## [0.0.33] - 2026-07-28

### Added

- Added System, Light, and Dark appearance modes with an optional AMOLED
  theme.
- Added swipe navigation between Home and Settings.
- Added optional progressive edge blur behind system bars and floating
  navigation.
- Added an icon splash screen with light and dark variants.

### Changed

- Standardized the app on a modern Material 3 interface with redesigned
  settings controls and a floating bottom navigation bar.
- Restored large refresh-rate controls on Home with animated press and
  selection shape morphing.
- Updated app branding and documentation to consistently use the `akiHz`
  name.
- Clarified that the project is provided as-is without maintenance, support,
  or update commitments.

### Fixed

- Fixed content insets and edge transitions around the status and navigation
  bars.
- Fixed regular dark mode incorrectly using pitch-black surfaces when AMOLED
  mode was disabled.
- Replaced the temporary disconnected-state flash during Shizuku startup with
  a loading indicator.

## [0.0.32] - 2026-07-27

### Added

- Added adaptive, round, legacy, and monochrome launcher icon resources.
- Added a 512×512 store listing icon.
- Stable releases from `main` and prereleases from `beta`.
- Standalone `arm64-v8a`, `armeabi-v7a`, `x86`, and `x86_64` APKs.
- A universal APK, SHA-256 checksums, and machine-readable release metadata.
- Regression tests for OEM override resolution and settings values.

### Changed

- Made refresh-rate commands report partial failures instead of false success.
- Made shell execution timeout-safe and resistant to output-buffer deadlocks.
- Unified selected-rate persistence between the app, tile, and watchdog.
- Made watchdog startup idempotent and prevented overlapping checks.
- Removed the permanent keep-alive foreground service.

### Fixed

- Made app and Quick Settings selections respond visually without waiting for
  OEM settings commands to finish.
- Fixed manual OEM overrides silently falling back to auto-detection.
- Fixed mode and boolean settings receiving literal refresh-rate values.
- Fixed reset leaving the watchdog able to restore a stale rate.
- Fixed Shizuku reconnection listener registration.

## [0.0.31] - 2026-06-29

### Changed

- Enlarged refresh-rate button text and height.

## [0.0.30] - 2026-06-29

### Fixed

- Fixed missing padding imports and replaced unavailable toggle components.
- Restored Hilt compatibility with the Android Gradle Plugin.

### Changed

- Introduced Hilt dependency injection, ViewModel and StateFlow UI state,
  repository boundaries, a domain layer, and Timber logging.

## [0.0.29] - 2026-06-05

### Added

- Added advanced settings actions and expanded project documentation.

## [0.0.28] - 2026-05-09

### Changed

- Marked the watchdog as untested across all supported devices.

## [0.0.27] - 2026-05-09

### Fixed

- Added bottom padding so settings are not obscured by navigation.

## [0.0.26] - 2026-05-09

### Removed

- Removed the current refresh-rate readout from the home screen.

## [0.0.25] - 2026-05-09

### Removed

- Removed lock mode.

## [0.0.24] - 2026-05-09

### Removed

- Removed battery-saver override handling.

## [0.0.23] - 2026-05-09

### Changed

- Simplified the preference UI styling.

## [0.0.22] - 2026-05-09

### Fixed

- Fixed a missing settings icon import.

## [0.0.21] - 2026-05-09

### Removed

- Removed App Monitor.

## [0.0.20] - 2026-05-09

### Fixed

- Prevented the watchdog from overriding profiles after notification overlays.

## [0.0.19] - 2026-05-09

### Fixed

- Prevented notification-bar activity from causing false app switches.

## [0.0.18] - 2026-05-09

### Fixed

- Coordinated watchdog and App Monitor overrides.

## [0.0.17] - 2026-05-09

### Fixed

- Restored the global refresh rate after leaving a profiled app.

## [0.0.16] - 2026-05-09

### Changed

- Disabled the package-query permission lint check.
- Completed a broad app-listing, architecture, and UX overhaul.

## [0.0.15] - 2026-05-09

### Fixed

- Fixed back-button navigation and polished the interface.

## [0.0.14] - 2026-05-09

### Fixed

- Corrected user-app filtering and moved loading off the UI thread.

## [0.0.13] - 2026-05-09

### Fixed

- Fixed a missing text-field import.

## [0.0.12] - 2026-05-09

### Fixed

- Fixed App Monitor accessibility detection and layout.

## [0.0.11] - 2026-05-09

### Added

- Added watchdog, App Monitor, and expanded OEM support.

### Changed

- Disabled the protected accessibility permission lint check.

## [0.0.10] - 2026-05-07

### Added

- Added refresh-rate-specific Quick Settings tile icons.

## [0.0.9] - 2026-05-07

### Added

- Added a foreground keep-alive service.

## [0.0.8] - 2026-05-07

### Changed

- Adopted Material navigation icons.

## [0.0.7] - 2026-05-07

### Changed

- Removed tests from the CI pipeline.

## [0.0.6] - 2026-05-07

### Added

- Added bottom navigation and the settings screen.
- Added version and update information.

## [0.0.5] - 2026-04-24

### Added

- Added realme support using the system peak-refresh-rate setting.
- Added initial project documentation.

## [0.0.4] - 2026-04-24

### Fixed

- Prevented duplicate activities when long-pressing the Quick Settings tile.

## [0.0.3] - 2026-04-24

### Fixed

- Made a Quick Settings tile long-press open akiHz instead of system settings.

## [0.0.2] - 2026-04-24

### Fixed

- Removed a blocking delay from refresh-rate switching.

## [0.0.1] - 2026-04-24

### Changed

- Updated CI to use `main` as the default branch.

## [0.0.0-beta.main.0] - 2026-04-24

### Added

- Added the initial Android application, Shizuku integration, CI, and tests.

[Unreleased]: https://github.com/anlaki-py/akihz/compare/v0.0.56...HEAD
[0.0.56]: https://github.com/anlaki-py/akihz/releases/tag/v0.0.56
[0.0.55]: https://github.com/anlaki-py/akihz/releases/tag/v0.0.55
[0.0.51]: https://github.com/anlaki-py/akihz/releases/tag/v0.0.51
[0.0.33]: https://github.com/anlaki-py/akihz/releases/tag/v0.0.33
[0.0.32]: https://github.com/anlaki-py/akihz/releases/tag/v0.0.32
[0.0.31]: https://github.com/anlaki-py/akihz/releases/tag/v0.0.31
[0.0.30]: https://github.com/anlaki-py/akihz/releases/tag/v0.0.30
[0.0.29]: https://github.com/anlaki-py/akihz/releases/tag/v0.0.29
[0.0.28]: https://github.com/anlaki-py/akihz/releases/tag/v0.0.28
[0.0.27]: https://github.com/anlaki-py/akihz/releases/tag/v0.0.27
[0.0.26]: https://github.com/anlaki-py/akihz/releases/tag/v0.0.26
[0.0.25]: https://github.com/anlaki-py/akihz/releases/tag/v0.0.25
[0.0.24]: https://github.com/anlaki-py/akihz/releases/tag/v0.0.24
[0.0.23]: https://github.com/anlaki-py/akihz/releases/tag/v0.0.23
[0.0.22]: https://github.com/anlaki-py/akihz/releases/tag/v0.0.22
[0.0.21]: https://github.com/anlaki-py/akihz/releases/tag/v0.0.21
[0.0.20]: https://github.com/anlaki-py/akihz/releases/tag/v0.0.20
[0.0.19]: https://github.com/anlaki-py/akihz/releases/tag/v0.0.19
[0.0.18]: https://github.com/anlaki-py/akihz/releases/tag/v0.0.18
[0.0.17]: https://github.com/anlaki-py/akihz/releases/tag/v0.0.17
[0.0.16]: https://github.com/anlaki-py/akihz/releases/tag/v0.0.16
[0.0.15]: https://github.com/anlaki-py/akihz/releases/tag/v0.0.15
[0.0.14]: https://github.com/anlaki-py/akihz/releases/tag/v0.0.14
[0.0.13]: https://github.com/anlaki-py/akihz/releases/tag/v0.0.13
[0.0.12]: https://github.com/anlaki-py/akihz/releases/tag/v0.0.12
[0.0.11]: https://github.com/anlaki-py/akihz/releases/tag/v0.0.11
[0.0.10]: https://github.com/anlaki-py/akihz/releases/tag/v0.0.10
[0.0.9]: https://github.com/anlaki-py/akihz/releases/tag/v0.0.9
[0.0.8]: https://github.com/anlaki-py/akihz/releases/tag/v0.0.8
[0.0.7]: https://github.com/anlaki-py/akihz/releases/tag/v0.0.7
[0.0.6]: https://github.com/anlaki-py/akihz/releases/tag/v0.0.6
[0.0.5]: https://github.com/anlaki-py/akihz/releases/tag/v0.0.5
[0.0.4]: https://github.com/anlaki-py/akihz/releases/tag/v0.0.4
[0.0.3]: https://github.com/anlaki-py/akihz/releases/tag/v0.0.3
[0.0.2]: https://github.com/anlaki-py/akihz/releases/tag/v0.0.2
[0.0.1]: https://github.com/anlaki-py/akihz/releases/tag/v0.0.1
[0.0.0-beta.main.0]: https://github.com/anlaki-py/akihz/releases/tag/v0.0.0-beta.main.0
