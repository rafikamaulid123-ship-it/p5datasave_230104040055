# Keva - Keep-Value Data Saver App

<div align="center">

![Keva Logo](doc/Screenshot%202025-12-25%20152807.png)

**Educational Practicum Project - Mobile Programming**

*Android app demonstrating SharedPreferences and File Handling with Modern UI*

[![Kotlin](https://img.shields.io/badge/Kotlin-2.0.21-blue.svg)](https://kotlinlang.org)
[![Compose](https://img.shields.io/badge/Jetpack%20Compose-1.5-green.svg)](https://developer.android.com/jetpack/compose)
[![Material3](https://img.shields.io/badge/Material%203-UI-orange.svg)](https://m3.material.io)
[![MinSDK](https://img.shields.io/badge/MinSDK-24-yellow.svg)](https://developer.android.com/about/versions/nougat)

</div>

---

## 📱 About

**Keva** (Keep-Value Data Saver) adalah aplikasi Android edukasi yang mengimplementasikan dua metode penyimpanan data lokal:
- **SharedPreferences** - Untuk data kecil berupa key-value pairs (string, boolean, dll)
- **File Handling** - Untuk menyimpan teks panjang di internal storage

Aplikasi ini dibangun dengan **Jetpack Compose** dan **Material 3 Design System**, menampilkan UI modern dengan dukungan **Dark Mode**.

---

## ✨ Features

### 🏠 Home Screen
- Welcome screen dengan logo Keva
- Card navigasi ke SharedPreferences dan File Handling demos
- Info tips untuk user guidance

### ⚙️ SharedPreferences Demo
- Form input untuk **Name** dan **NIM** (Student ID)
- Toggle **"Remember Me"** untuk simulasi login persistence
- Toggle **"Dark Mode"** dengan real-time theme switching
- Buttons: **SAVE**, **READ**, **CLEAR**
- Preview card untuk menampilkan saved data
- Data persistence setelah app restart

### 📝 File Handling Demo
- Text editor untuk membuat/edit notes
- Auto-add `.txt` extension
- File operations: **CREATE**, **READ**, **UPDATE**, **DELETE**
- File list dengan file picker
- Character counter
- Highlight selected file
- Real-time file list refresh

### ℹ️ About Screen
- App info dengan package name & version
- Quick Tips dengan scrollable chips
- Share app functionality
- Educational information tentang arsitektur app

### 🎨 Design Highlights
- **Material 3 Design** - Modern, accessible components
- **Dark Mode Support** - Full light/dark theme
- **Gradient Cards** - Eye-catching UI elements
- **Teal/Green Color Scheme** - Professional palette
- **Smooth Animations** - Enhanced UX
- **Toast Notifications** - User feedback

---

## 📸 Screenshots

### Light Mode

<div align="center">

| Home Screen | SharedPreferences | Files | About |
|------------|-------------------|-------|-------|
| ![Home](doc/Screenshot%202025-12-25%20152807.png) | ![SharedPrefs](doc/Screenshot%202025-12-25%20152906.png) | ![Files](doc/Screenshot%202025-12-25%20153101.png) | ![About](doc/Screenshot%202025-12-25%20153146.png) |

</div>

### Dark Mode

<div align="center">

| Home Screen | SharedPreferences | Files | About |
|------------|-------------------|-------|-------|
| ![Home Dark](doc/Screenshot%202025-12-25%20153211.png) | ![SharedPrefs Dark](doc/Screenshot%202025-12-25%20153258.png) | ![Files Dark](doc/Screenshot%202025-12-25%20153315.png) | ![About Dark](doc/Screenshot%202025-12-25%20153329.png) |

</div>

---

## 🏗️ Architecture

Aplikasi menggunakan **Clean Architecture** dengan pemisahan layer:

```
app/
├── data/                    # Data Layer
│   ├── prefs/              # SharedPreferences
│   │   ├── Prefs.kt
│   │   └── PreferencesRepository.kt
│   └── files/              # File Handling
│       ├── FileModels.kt
│       └── FilesRepository.kt
│
├── navigation/              # Navigation Layer
│   ├── Dest.kt             # Destinations
│   ├── NavGraph.kt         # Navigation graph
│   └── NavExt.kt           # Extensions
│
├── ui/                      # UI Layer
│   ├── screens/            # Composable screens
│   │   ├── HomeScreen.kt
│   │   ├── SharedPrefsScreen.kt
│   │   ├── FilesScreen.kt
│   │   └── AboutScreen.kt
│   └── theme/              # Theme & styling
│       ├── Color.kt
│       └── Theme.kt
│
└── MainActivity.kt          # Entry point
```

### Tech Stack

- **Language**: Kotlin 2.0.21
- **UI Framework**: Jetpack Compose
- **Design System**: Material 3
- **Navigation**: Navigation Compose 2.8.5
- **Min SDK**: 24 (Android 7.0 Nougat)
- **Target SDK**: 36

---

## 🚀 Getting Started

### Prerequisites

- **Android Studio** Hedgehog (2023.1.1) or later
- **JDK** 17 or 21
- **Android SDK** 24+
- **Gradle** 8.13

### Installation

1. **Clone repository** atau download ZIP
   ```bash
   git clone <repository-url>
   cd p5datasave_230104040055
   ```

2. **Open project di Android Studio**
   - File → Open → Pilih folder project
   - Tunggu Gradle sync selesai

3. **Build project**
   - Build → Make Project (Ctrl+F9)

4. **Run aplikasi**
   - Run → Run 'app' (Shift+F10)
   - Pilih emulator atau physical device

### Build via Command Line (Optional)

```bash
# Windows
.\gradlew assembleDebug

# Linux/Mac
./gradlew assembleDebug
```

> **Note**: Jika mengalami build error di command line, gunakan Android Studio yang akan auto-handle JDK compatibility.

---

## 📚 How to Use

### SharedPreferences Demo

1. Navigate ke **SharedPrefs** tab dari BottomNavigationBar
2. Input **Name** dan **NIM**
3. Toggle **"Remember Me"** jika ingin simulate login
4. Toggle **"Dark Mode"** untuk switch theme
5. Tap **SAVE** untuk menyimpan data
6. Tap **READ** untuk load dan display saved data
7. Tap **CLEAR** untuk hapus data (dark mode preference tetap tersimpan)
8. Close dan re-open app → Dark mode preference akan persist

### File Handling Demo

1. Navigate ke **Files** tab
2. Ensure **"New File"** toggle ON
3. Input **Title** untuk nama file
4. Tulis notes di **"Your Note"** text area
5. Tap **SAVE** → File akan tersimpan dengan extension .txt
6. Click file di list untuk load ke editor
7. Edit content dan **SAVE** untuk update
8. Tap **DELETE** atau delete icon untuk hapus file

---

## 🎓 Learning Objectives

Praktikum ini mengajarkan:

✅ **SharedPreferences** - Persistent storage untuk data sederhana
✅ **Internal File Storage** - Operasi file tanpa permission
✅ **Jetpack Compose** - Modern declarative UI
✅ **Navigation Component** - Screen routing dengan state management
✅ **Material 3 Theming** - Light/Dark mode implementation
✅ **Repository Pattern** - Data layer abstraction
✅ **Clean Architecture** - Separation of concerns

---

## 📝 Key Concepts

### SharedPreferences
- Key-value storage untuk small data
- Cocok untuk: settings, user preferences, flags
- Tidak cocok untuk: large data, complex objects
- Data tersimpan di XML file `/data/data/<package>/shared_prefs/`

### Internal File Storage
- Private file storage per aplikasi
- Tidak butuh runtime permission
- Auto-deleted saat app uninstall
- Cocok untuk: notes, logs, cache data
- Path: `Context.filesDir`

### Material 3 Design
- Modern design language dari Google
- Dynamic color theming
- Enhanced accessibility
- Consistent components

---

## 🛠️ Dependencies

```kotlin
dependencies {
    // Core
    implementation("androidx.core:core-ktx:1.17.0")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.10.0")
    
    // Compose
    implementation(platform("androidx.compose:compose-bom:2024.09.00"))
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-graphics")
    implementation("androidx.compose.ui:ui-tooling-preview")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.activity:activity-compose:1.12.2")
    
    // Navigation
    implementation("androidx.navigation:navigation-compose:2.8.5")
}
```

---

## 👨‍💻 Author

**Praktikum Mobile Programming**
- Package: `id.antasari.p5datasave_230104040055`
- Version: 1.0

---

## 📄 License

Educational project - Learning purposes only

---

## 🙏 Acknowledgments

- Material Design 3 Guidelines
- Jetpack Compose Documentation
- Android Developers Community

---

<div align="center">

**Made with ❤️ using Jetpack Compose**

</div>
