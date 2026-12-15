# Security Policy

## Official downloads

The only official sources for downloading akiHz are:

- **GitHub Releases:** <https://github.com/anlaki-py/akihz/releases>
- **Official website:** <https://akihz.anlaki.dev/>

Builds hosted on third-party app stores, mirrors, or re-uploads are unofficial and
may be modified or unsafe.
Every official GitHub release includes `checksums-sha256.txt` and `release-metadata.json`
with the SHA-256 hash for each APK and the signing certificate fingerprint so you can
verify a download before installing it.

## Supported versions

Security fixes, if any are made, apply only to the latest stable release on `main`
and the latest prerelease on `beta`. Older versions are not maintained.

## Privileged access and permissions

akiHz uses privileged system access to do its job:

- **Shizuku or Root:** writes display refresh-rate keys and reads SurfaceFlinger TimeStats for FPS monitoring.
- **Display over other apps (`SYSTEM_ALERT_WINDOW`):** draws the floating FPS counter.
- **Notifications and foreground service:** keeps the Quick Settings controls and FPS monitor active when enabled.
- **Internet and package installation:** checks GitHub Releases for updates, downloads official APKs, verifies their SHA-256 checksum, and hands them to the Android installer.

Review the source code before granting Shizuku or root access on your device.

## Reporting a vulnerability

Report suspected security issues privately through GitHub's private vulnerability
reporting on this repository (`Security` tab → `Advisories` → `Report a vulnerability`):

<https://github.com/anlaki-py/akihz/security/advisories/new>

Include:

- A short description of the issue and its impact
- Steps to reproduce it
- The akiHz version, Android version, and access method (Shizuku or Root)

Please do not publish exploit details in public issues or pull requests before a
maintainer has had a chance to review them.

## Expectations

akiHz is a personal open-source project provided as is under the [MIT License](LICENSE).
There is no guaranteed response time, SLA, or bug bounty program.
