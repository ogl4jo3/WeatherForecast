# WeatherForecast

A modern Android weather forecast application built with Kotlin and Jetpack Compose, following Android development best practices and clean architecture principles.

## Features

- **City Selection**: Support for multiple cities in Taiwan (Taipei, New Taipei, Taoyuan, Taichung, Tainan, Kaohsiung) via bottom sheet modal
- **Current Weather**: Display real-time weather information including temperature, weather condition, high/low temperatures
- **Hourly Forecast**: Hourly weather forecast with date, time, weather condition, and temperature for each forecast item
- **Dark Mode Support**: Automatic adaptation to system theme settings

## Screenshots

### Home Screen
![Home Screen](docs/Screenshot_home.png)

### City Selection
![City Selection](docs/Screenshot_sheet.png)

## Project Architecture

This project follows a multi-module architecture based on the Separation of Concerns principle. The modules are organized as follows:

### App Module
- **Responsibility**: Application entry point
- **Description**: Contains `MainActivity` and app-level configurations, responsible for integrating feature modules and setting up the application theme

### Core Modules

#### `core:common`
- **Responsibility**: Shared utilities and infrastructure
- **Description**: Provides common utility classes, extension functions, and infrastructure code used across the entire application

#### `core:data`
- **Responsibility**: Data layer abstraction
- **Description**: Implements the Repository pattern, serving as an abstraction layer for data sources and coordinating access to network and local data
- **Key Components**:
  - `WeatherRepository`: Unified interface for weather data access
  - `CityRepository`: Unified interface for city data access

#### `core:designsystem`
- **Responsibility**: Design system and UI components
- **Description**: Defines the application's visual style, including themes, colors, typography, and reusable Compose UI components
- **Key Components**:
  - `WeatherForecastTheme`: Application theme definition
  - Material 3 design system integration

#### `core:model`
- **Responsibility**: Data model definitions
- **Description**: Defines data structures used throughout the application, ensuring type safety
- **Key Models**:
  - `City`: City information
  - `CurrentWeatherData`: Current weather data
  - `ForecastData`: Forecast data

#### `core:network`
- **Responsibility**: Network communication layer
- **Description**: Handles all network requests, integrating Retrofit with the OpenWeatherMap API
- **Key Components**:
  - `WfNetworkDataSource`: Network data source interface
  - `RetrofitWfNetworkDataSource`: Retrofit implementation
  - `DemoWfNetworkDataSource`: Demo mode implementation (for testing)
  - Network data models (`NetworkCurrentWeatherData`, `NetworkForecastData`, etc.)

#### `core:testing`
- **Responsibility**: Testing utilities and shared test code
- **Description**: Provides testing utility classes, fake data, and test doubles

### Feature Modules

#### `feature:weather`
- **Responsibility**: Weather feature implementation
- **Description**: Implements the complete weather query and display functionality
- **Key Components**:
  - `WeatherScreen`: Weather screen UI
  - `WeatherViewModel`: Screen logic and state management

### Build-Logic Module
- **Responsibility**: Build logic and convention plugins
- **Description**: Centralized Gradle build configuration, providing reusable convention plugins

## Tech Stack

- **Language**: Kotlin
- **UI Framework**: Jetpack Compose
- **Architecture Pattern**: MVVM (Model-View-ViewModel)
- **Dependency Injection**: Hilt
- **Networking**: Retrofit + OkHttp
- **Serialization**: Kotlinx Serialization
- **Asynchronous Processing**: Kotlin Coroutines + Flow
- **Testing**: JUnit, Kotlinx Coroutines Test

## Setup

### Getting an OpenWeatherMap API Key

1. Visit [OpenWeatherMap](https://openweathermap.org/api) and create an account
2. Obtain your API Key from the dashboard
3. Create a `local.properties` file in the project root directory (if it doesn't exist)
4. Add the following content:
   ```properties
   OPEN_WEATHER_API_KEY=your_api_key_here
   ```

## Project Structure

```
WeatherForecast/
├── app/                          # Application module
├── core/
│   ├── common/                   # Shared utilities
│   ├── data/                     # Data layer
│   ├── designsystem/             # Design system
│   ├── model/                    # Data models
│   ├── network/                  # Network layer
│   └── testing/                  # Testing utilities
├── feature/
│   └── weather/                  # Weather feature
├── build-logic/                  # Build convention plugins
└── docs/                         # Documentation and screenshots
```
