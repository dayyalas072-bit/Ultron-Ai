# Ultron AI — Android starter

This repository contains a **buildable UI starter**, not a completed offline AI assistant.

## Included
- Android Kotlin + Jetpack Compose project
- Futuristic cyan/orange holographic HUD-inspired screen
- GitHub Actions workflow to build and upload a debug APK

## Not yet integrated
- Gemma 2 2B GGUF inference
- llama.cpp Android/JNI runtime
- Telugu/English offline speech recognition and text-to-speech
- Persistent chat memory

The chat screen currently displays a UI-test response. It does not run Gemma yet.

## Build
Open this folder in Android Studio and sync Gradle, or push to GitHub and run **Actions → Android APK Build**. Download the `ultron-ai-debug-apk` artifact from the completed workflow.

## Model file
Do not commit the 1.7 GB `.gguf` model into Git. Keep it on the device or distribute it separately through an appropriate model hosting/release mechanism. The app must be updated to import the model into app storage before inference can work offline.
