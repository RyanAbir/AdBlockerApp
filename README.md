# Shield Ad Blocker 🛡️

[![Kotlin](https://img.shields.io/badge/Kotlin-2.0-7F52FF.svg?style=flat&logo=kotlin&logoColor=white)](https://kotlinlang.org)
[![Android](https://img.shields.io/badge/Platform-Android-3DDC84.svg?style=flat&logo=android&logoColor=white)](https://developer.android.com)
[![License](https://img.shields.io/badge/License-MIT-blue.svg?style=flat)](LICENSE)
[![Material Design 3](https://img.shields.io/badge/Design-Material%203-purple.svg?style=flat&logo=materialdesign&logoColor=white)](https://m3.material.io/)

**Shield Ad Blocker** is a lightweight, privacy-focused Android application that blocks ads and trackers system-wide without requiring root access. It leverages the Android `VpnService` API to create a local DNS sinkhole, filtering unwanted content at the network level while keeping your data private.

---

## ✨ Key Features

*   **System-wide Ad Blocking**: Blocks ads in browsers, games, and third-party apps.
*   **No Root Required**: Works on standard Android devices using the native VPN API.
*   **Material Design 3 UI**: A modern, adaptive interface that supports **Light** and **Dark** themes.
*   **Battery Efficient**: Uses a local loopback interface; no traffic is sent to external proxy servers.
*   **Reactive Architecture**: Built with Kotlin Coroutines and StateFlow for seamless UI updates.

---

## 📱 UI Preview

| Inactive State | Active State | Dark Mode |
|:---:|:---:|:---:|
| ![Inactive](docs/screenshot_inactive.png) | ![Active](docs/screenshot_active.png) | ![Dark Mode](docs/screenshot_dark.png) |

*(Note: The UI automatically adapts to system theme settings)*

---

## 🛠️ Technical Architecture

This project demonstrates modern Android development practices:

*   **Language**: 100% Kotlin.
*   **Concurrency**: **Kotlin Coroutines** for background network operations.
*   **State Management**: **StateFlow** for reactive communication between the Background Service and UI.
*   **UI Toolkit**: XML with **ViewBinding** and **Material Components for Android (M3)**.
*   **Core API**: `android.net.VpnService`.

### How It Works
1.  **Local Interface**: The app creates a local VPN interface using `VpnService.Builder`.
2.  **DNS Interception**: It configures the network to use **AdGuard DNS** (`94.140.14.14`), known for filtering ad domains.
3.  **Split Tunneling**: The app configures the interface to handle DNS requests while allowing standard data traffic (videos, images, downloads) to bypass the VPN tunnel. This ensures maximum internet speed and prevents "no network" issues.
4.  **Lifecycle Management**: The service manages its own lifecycle and communicates status updates to the Activity via a `StateFlow` observable.

---

## ⚠️ Limitations

*   **YouTube Ads**: This app **cannot** block video ads inside the official YouTube app. Google serves these ads from the same domains as the video content, making them impossible to block via DNS filtering alone.
*   **Single VPN Slot**: Android only allows one active VPN connection at a time. Using Shield Ad Blocker will disconnect other VPN apps.

---

## 🚀 Getting Started

### Prerequisites
*   Android Studio Koala or newer.
*   JDK 11+.
*   Android Device or Emulator running API 24 (Android 7.0) or higher.

### Installation
1.  **Clone the repository**:
    ```bash
    git clone https://github.com/RyanAbir/AdBlockerApp.git
    ```
2.  **Open in Android Studio**:
    *   Select `File > Open` and choose the project directory.
    *   Allow Gradle to sync.
3.  **Build and Run**:
    *   Connect a device or start an emulator.
    *   Click the green **Run** (Play) button.
4.  **Permissions**:
    *   Tap "Start Ad Blocker".
    *   Accept the system dialog: *"AdBlockerApp wants to set up a VPN connection..."*

---

## 🔮 Roadmap & Future Improvements

*   [ ] **Allowlist/Blocklist**: Add UI for users to exclude specific apps from the VPN.
*   [ ] **Custom DNS**: Allow users to input their own DNS providers (e.g., Cloudflare, NextDNS).
*   [ ] **Traffic Stats**: Visualize the number of blocked requests using a graph.
*   [ ] **Quick Settings Tile**: Add a button to the notification shade for quick toggling.

---

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

---

## 👨‍💻 Author

**Ryan Abir**
*   [GitHub](https://github.com/RyanAbir)
*   [LinkedIn](https://linkedin.com/in/ryanabir) (Replace with your actual link)

*Built with ❤️ using Kotlin and Android Jetpack*
