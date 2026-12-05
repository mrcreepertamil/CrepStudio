# CreepStudio

A free Android music-production app inspired by the workflow of desktop and mobile digital audio workstations.

## Current status

**Early preview — 0.1.0**

The repository now contains the starter Android application built with Kotlin and Jetpack Compose. The first screen includes:

- Dark CreepStudio interface
- Pattern, Piano Roll, and Mixer navigation placeholders
- Interactive 16-step kick sequencer
- Basic project information (tempo, time signature, active pattern)

The step sequencer is currently a UI prototype: it does not play audio or save patterns yet.

## Tech stack

- Kotlin
- Android SDK
- Jetpack Compose
- Material 3

## Build

1. Open this repository in Android Studio.
2. Allow Gradle to sync and download the Android dependencies.
3. Use JDK 17.
4. Run the `:app` configuration on an Android device or emulator (Android 8.0 / API 26 or newer).

## Roadmap

1. Build the pattern editor and editable drum lanes.
2. Add project data models and local save/load.
3. Implement reliable audio playback and timing.
4. Add the Piano Roll.
5. Add instruments, mixer channels, and effects.
6. Add WAV export.

CreepStudio is an independent project. It does not use FL Studio's proprietary code, branding, or assets.
