# Smart Study Timer — CP3406/CP5307 Utility App

## Overview
Smart Study Timer is a Jetpack Compose Android utility app that helps students stay focused by combining a customizable countdown timer with motivational quotes fetched from a live API.

## Features

### 1. Utility Screen
- Countdown timer with Start, Pause, and Reset controls
- Displays current timer duration (controlled by Settings)
- "Motivation Boost" section that fetches a random motivational quote from the ZenQuotes API on demand

### 2. Settings Screen
- Slider to adjust study timer duration (5–60 minutes)
- Changing the duration automatically resets the timer on the Utility screen, demonstrating that Settings controls the main screen

### 3. Bottom Navigation
- Switch easily between Utility and Settings screens

## Architecture
- **MVVM pattern** using `TimerViewModel` (extends `ViewModel`) to manage timer state and quote state
- **Repository pattern** using `QuoteRepository` to handle networking logic separately from UI
- **Retrofit + Gson** for REST API networking
- **Kotlin Coroutines** for asynchronous timer countdown and API calls
- **Jetpack Compose + Material 3** for UI

## Networking
The app fetches a daily motivational quote from the free ZenQuotes API (`https://zenquotes.io/api/today`) using Retrofit. Network errors are handled gracefully with a fallback message.

## Key Concepts Covered

| Week | Concept | Used In |
|------|---------|---------|
| 1 | Kotlin + Android Studio | MainActivity.kt |
| 2 | Jetpack Compose Layouts | UtilityApp(), UtilityScreen(), SettingsScreen() |
| 3 | Material Design 3 | CP3406_CP5603UtilityAppStarterTemplateTheme, MaterialTheme.typography |
| 4 | ViewModel | TimerViewModel.kt |
| 5 | Retrofit / Networking | QuoteRepository.kt |

## Tech Stack
- Kotlin
- Jetpack Compose
- Material Design 3
- Retrofit2 + Gson Converter
- Kotlin Coroutines
- Android ViewModel

## How to Run
1. Clone this repository
2. Open in Android Studio
3. Sync Gradle
4. Run on an emulator or physical device with internet access

## Author
[Wai Linn Aung] — CP3406/CP5307 Assignment 1