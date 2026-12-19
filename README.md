# Little Puzzle World

Vibrant, offline-first educational puzzle app for children aged 3–4, built for Android.

## Overview

Little Puzzle World combines visual puzzle solving, vocabulary development, listening, speech practice, and simple sentence learning in a child-friendly Android app. Complete a picture puzzle, then learn the name and meaning of the picture in English and Hindi.

## Tech Stack

- **Platform:** Android (minSdk 35 / Android 15)
- **Language:** Kotlin
- **UI:** Jetpack Compose + Material 3
- **Architecture:** MVVM (UI / domain / data separation)
- **Persistence:** Room (local database)
- **Image loading:** Coil
- **Audio:** Android Media3
- **Dependency injection:** Hilt
- **Build:** Gradle (Kotlin DSL)
- **CI/CD:** GitHub Actions

## Project Structure

```
app/
  src/main/
    java/com/littlepuzzleworld/
      di/             # Hilt modules
      domain/         # business logic, use cases, models
      data/           # repositories, Room entities/DAOs, datasources
      ui/             # Compose screens, viewmodels, themes
      audio/          # Media3 audio manager
      puzzle/         # puzzle engine (missing piece + jigsaw)
      storage/        # local image + progress storage
    res/
      values/         # themes, colors, typography, strings (en/hi)
      drawable/       # vector icons, mascot, branding
```

## Getting Started

### Prerequisites

- Android Studio (latest stable)
- Android SDK with API level 35 (Android 15) installed
- JDK 17 or higher

### Build

You have Gradle 9.9.4 installed locally. Build directly:

```bash
# Debug APK
gradle assembleDebug

# Signed release APK/AAB (configure signing in local.properties / GitHub secrets)
gradle assembleRelease
```

Optionally, regenerate the Gradle Wrapper for a self-contained project:

```bash
gradle wrapper --gradle-version 9.9.4
```

Then use `./gradlew` instead of `gradle`.

### GitHub Actions

Builds run on push to `main` and on manual `workflow_dispatch`. The debug APK is uploaded as a workflow artifact. Release signing is configured through GitHub secrets (never committed).

```
.github/workflows/android-build.yml
```

## Requirements

See `REQUIREMENTS.md` for the full product requirements draft.

## License

Private educational project.