# Changelog

All notable changes to this project will be documented in this file.

## [Unreleased]

### Added
- Initial release of Shield Ad Blocker.
- Core `VpnService` implementation for local DNS filtering.
- Material Design 3 UI with support for Light/Dark themes.
- Animated Power Button for VPN toggling.
- Settings screen with:
    - Auto-start toggle
    - Debug logging toggle
    - Dark mode toggle
- IPv6 support and leak protection.
- AdGuard DNS integration (Default and Family Protection).

### Fixed
- Resolved "No Network" issue by implementing Split Tunneling correctly.
- Fixed UI state synchronization using `StateFlow`.
- Corrected memory leaks in background service threads.

### Changed
- Refactored `MainActivity` to use `ViewBinding`.
- Migrated to AndroidX Activity Result API.
