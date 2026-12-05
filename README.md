# CrepStudio

A free Android music-production app built with Kotlin and Jetpack Compose.

## Current status

**Early preview — 0.2.0**

Current prototype features:
- Dark CrepStudio interface
- Pattern, Piano Roll, and Mixer views
- Interactive 16-step kick sequencer
- Interactive 8-note × 16-step Piano Roll grid
- Local saving and automatic loading of sequencer and Piano Roll patterns

The sequencer and Piano Roll are currently UI editors. Audio playback, instruments, and full project-file management are not implemented yet.

## Tech stack

- Kotlin
- Android SDK
- Jetpack Compose
- Material 3

## Build

1. Open this repository in Android Studio.
2. Allow Gradle to sync and download dependencies.
3. Use JDK 17.
4. Run the `:app` configuration on an Android device or emulator (Android 8.0 / API 26 or newer).

## Roadmap

1. Implement audio playback and accurate timing.
2. Add playable instruments and piano input.
3. Expand the Piano Roll with note lengths and editing tools.
4. Build mixer channels and effects.
5. Add complete project save/load and WAV export.

CrepStudio is an independent project and does not use FL Studio's proprietary code, branding, or assets.
