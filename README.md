# Digital Wallet Android App

A modern Digital Wallet / Fintech Android application built with Jetpack Compose following the MVVM architecture pattern. The application implements the Home, History, and Profile screens based on the provided Figma design and demonstrates clean architecture, reusable UI components, and modern Android development practices.

---

## Screenshots

| Home | History | Profile |
|--------|--------|--------|
| Implemented | Implemented | Implemented |

---

## Features

### Home Screen
- User header with reward button and notification icon
- Wallet balance card
- Top Up and Send actions
- Service grid (Electricity, Water Bill, Phone Credit, Internet, E-Money, G-Voucher, Netflix, More)
- Today's Promotions horizontal carousel
- Nearby Merchant horizontal list

### History Screen
- Transaction History header
- Search bar with filter icon
- Transaction list
- Income and expense indicators
- Transaction status display

### Profile Screen
- User profile information
- Verified account badge
- Settings menu
- Logout action

### Bottom Navigation
- Home
- Merchant (Placeholder)
- Scan (Placeholder)
- History
- Profile

---

## Tech Stack

| Category | Technology |
|-----------|------------|
| Language | Kotlin |
| UI | Jetpack Compose |
| Architecture | MVVM |
| Navigation | Navigation Compose |
| State Management | StateFlow + Coroutines |
| Dependency Injection | Hilt (Optional) |
| Async Programming | Kotlin Coroutines |
| Minimum SDK | 26 |
| Build Tool | Gradle |

---

## Project Structure

```text
com.example.walletapp

├── core
│   ├── navigation
│   ├── ui
│   │   ├── components
│   │   └── theme
│
│
├── data
│   ├── datasource
│   ├── model
│   └── repository
│
├── di
│
├── feature
│   ├── home
│   ├── history
│   ├── profile
│   ├── merchant
│   └── scan
│
├── MainActivity.kt
└── WalletApp.kt
```

---

## Architecture

The application follows the MVVM (Model-View-ViewModel) architecture pattern.

### Layer Responsibilities

#### UI Layer
- Jetpack Compose screens
- Reusable UI components
- State rendering
- User interactions

#### ViewModel Layer
- Business logic
- UI state management
- Data preparation
- Event handling

#### Repository Layer
- Provides application data
- Acts as a single source of truth
- Supplies mock data for the application

#### Data Layer
- Models
- Mock data source
- Repository implementation

---

## State Management

The application uses:

- Kotlin Coroutines
- StateFlow
- Immutable UI State classes

Example flow:

```text
Repository
    ↓
ViewModel
    ↓ StateFlow
Composable Screen
```

UI observes StateFlow using:

```kotlin
collectAsStateWithLifecycle()
```

This ensures lifecycle-aware state collection and proper Compose recomposition.

---

## Implemented Screens

| Screen | Status |
|----------|--------|
| Home | ✅ Implemented |
| History | ✅ Implemented |
| Profile | ✅ Implemented |
| Merchant | ⚠️ Placeholder |
| Scan | ⚠️ Placeholder |

---

## Design Reference

Figma Design:

https://www.figma.com/design/vJI3Bef6glnZWKY5jxr61Z/Android-Recruitment-Task-04

The implementation aims to closely match:
- Colors
- Typography
- Spacing
- Elevation
- Card layouts
- Bottom navigation behavior

---

## Setup Instructions

### Requirements

- Android Studio Narwhal or newer
- JDK 17
- Android SDK 36
- Gradle 8+

### Clone Repository

```bash
git clone https://github.com/moktar/WalletApp.git
```

### Open Project

Open the project using Android Studio.

### Build

```bash
./gradlew assembleDebug
```

### Run

```bash
./gradlew installDebug
```

Or simply click Run in Android Studio.

---

## Build Artifact

Generate Debug APK:

```bash
./gradlew assembleDebug
```

APK location:

```text
WalletApp/app-release.apk
```

---
