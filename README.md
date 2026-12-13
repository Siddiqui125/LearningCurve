# Learning Curve

An Android application demonstrating modern Android development practices with Jetpack Compose, clean architecture, and MVVM pattern.

## Project Overview

Learning Curve is a Pokemon-themed Android app that showcases:
- **Jetpack Compose** for modern native UI development
- **Clean Architecture** with separation of concerns (data, domain, presentation layers)
- **MVVM** (Model-View-ViewModel) pattern
- **Retrofit2** for API communication
- **Coil** for image loading
- **Coroutines** and Flow for asynchronous programming
- **MockWebServer** for unit testing

## Project Structure

```
LearningCurve/
├── app/
│   ├── src/main/          # Main source set
│   ├── src/test/          # Unit tests (local JVM tests)
│   └── src/androidTest/   # Instrumented tests (Android devices)
├── gradle/               # Gradle wrapper configuration
├── build.gradle.kts      # Root build configuration
└── settings.gradle.kts   # Project settings
```

## Key Features

- **Pokemon Listing**: Browse Pokemon with pagination and infinite scroll
- **Detail View**: View detailed information about specific Pokemon including stats, types, and flavor text
- **Search Functionality**: Search Pokemon by name
- **Type Filtering**: Filter Pokemon by type (Fire, Water, Grass, etc.)
- **Image Loading**: Async image loading using Coil library
- **Material Design**: Modern UI using Material Design 3 components

## Technology Stack

- **Language**: Kotlin
- **UI Framework**: Jetpack Compose
- **Architecture**: Clean Architecture + MVVM
- **Networking**: Retrofit2 with Gson Converter
- **Image Loading**: Coil (io.coil-kt.coil3)
- **Dependency Injection**: Manual (lazy delegates)
- **Testing**: JUnit, MockWebServer, Kotlin Test

## Project Modules

- **app**: Contains the application code with source sets:
  - `main`: Application logic and UI
  - `test`: Unit tests (local, no device required)
  - `androidTest`: Instrumented tests (run on device/emulator)

## Recent Changes

### Bug Fixes
- Fixed missing closing parenthesis in `PokemonListViewModel.loadMore()`
- Changed `PAGE_SIZE` from `0` to `20` for proper pagination
- Fixed invalid `replaceFirstChar` lambda syntax in `PokemonListScreen`
- Removed unnecessary `import kotlin.getValue` from `MainActivity`
- Fixed typo: `"Loading.."` → `"Loading..."` in `PokemonDetailScreen`

### New Unit Tests
- `PokemonMapperTest.kt` - Tests API-to-domain mapping
- `PokemonRepositoryTest.kt` - Repository operations with MockWebServer
- `PokemonListUiStateTest.kt` - UI state handling tests
- `PokemonListViewModelTest.kt` - ViewModel operation tests

## Building the Project

This project requires Android SDK. To build:

```bash
./gradlew assembleDebug
```

Or to run unit tests:

```bash
./gradlew test
```

## License

This project is licensed under the MIT License.