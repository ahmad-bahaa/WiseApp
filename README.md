# WiseApp - Random Advice Generator

A simple Android application that fetches and displays random pieces of advice from the Advice Slip API.

## Features
- Fetches random advice on startup.
- "Get New Advice" button to refresh content.
- Error handling with "Retry" functionality.
- Beautiful Material 3 UI.
- Jetpack Compose Previews for different states (Loading, Success, Error).

## Tech Stack & Architecture
- **Language:** Kotlin
- **UI:** Jetpack Compose (Material 3)
- **Architecture:** MVVM (Model-View-ViewModel)
- **Networking:** Retrofit + OkHttp
- **JSON Parsing:** Kotlinx Serialization
- **Concurrency:** Kotlin Coroutines & StateFlow
- **Minimum SDK:** 24
- **Target SDK:** 36

## API Reference
This app uses the [Advice Slip JSON API](https://api.adviceslip.com/).
- **Endpoint:** `GET https://api.adviceslip.com/advice`

## Setup
1. Clone the repository.
2. Open the project in Android Studio.
3. Build and run on an emulator or physical device.
