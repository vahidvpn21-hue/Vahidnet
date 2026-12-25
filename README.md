# VahidNet Android

Bilingual Persian/English Android VPN client project using Jetpack Compose and the sing-box libbox Android runtime dependency.

## Build
GitHub Actions builds a debug APK on pushes to `main` and manual workflow dispatch. Download it from the workflow run's **Artifacts** section.

## Current implementation status
- Home, server-list, profile-manager and settings screens.
- Local profile entry and removal in the UI.
- sing-box libbox Android dependency pinned to 1.14.11; JitPack repository configured.
- Android network permissions and minSdk 24.

## Not yet operational
The VPN engine is **not yet wired to Android VpnService**. The app does not currently establish a tunnel or route traffic through profiles. Profile persistence, protocol link parsing/config generation, subscription and QR/file import, VPN permission/service lifecycle, live traffic statistics, connection logs and physical-device tests remain to be implemented.

## Security and licensing
Treat public profiles as untrusted: the remote operator may observe traffic metadata and potentially unencrypted traffic. Do not import unknown profiles. sing-box/libbox is GPL-3.0; distribution must include applicable license notices and corresponding source obligations. See the upstream libbox Android distribution and sing-box project.
