# Privacy Policy

akiHz does not collect, track, sell, or share personal data. There are no ads,
analytics SDKs, telemetry, or user accounts.

## Data stored on your device

All settings and logs stay on your device:

- **Preferences:** refresh-rate choices, tile selections, theme settings, FPS overlay layout, update schedule, and access method (Shizuku or Root) are stored locally in app preferences.
- **Diagnostic and crash logs:** release and debug builds save local warnings, errors, uncaught crashes, recent Android process exit records, and short theme/lifecycle event logs in private app storage. You can view, copy, share, or delete these logs under **Settings → Developer → Debug options → Error logs** (unlocked by holding the Version row in **Settings → About**). Logs are never uploaded automatically.
- **Performance recordings:** optional performance monitor recordings are written locally to app cache only when you start a recording, and leave your device only if you choose to save or share the file.

Uninstalling akiHz removes local app data (subject to your device's standard Android backup settings).

## Network activity

akiHz uses the internet only for update checks and links you open yourself:

- **Update checks:** when you tap Check for updates or enable scheduled checks under **Settings → Updates**, akiHz requests release metadata from the GitHub API (`https://api.github.com/repos/anlaki-py/akihz/releases`) and, if you start a download, downloads the APK from GitHub Releases. Those requests are subject to [GitHub's Privacy Statement](https://docs.github.com/en/site-policy/privacy-policies/github-general-privacy-statement).
- **External links:** tapping Website, GitHub, Donate, or License on the About page opens that link in your browser.

No other network connections are made.

## System access and permissions

- **Shizuku or Root:** used only to read and update refresh-rate settings and to read SurfaceFlinger FPS statistics.
- **Overlay (`SYSTEM_ALERT_WINDOW`):** used only to display the floating FPS pill and its controls.
- **Notifications and battery optimization exemption:** used only to show update alerts and keep the optional Keep-alive or FPS Monitor foreground services running.
- **Install packages (`REQUEST_INSTALL_PACKAGES`):** used only to open the Android installer for an update APK you chose to download.

## Official downloads

Official builds are distributed only through [GitHub Releases](https://github.com/anlaki-py/akihz/releases)
and [akihz.anlaki.dev](https://akihz.anlaki.dev/). This privacy policy applies only
to official unmodified builds from those two sources.
