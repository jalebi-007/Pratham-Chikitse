# Pratham-Chikitse

Pratham-Chikitse is an offline Android first-aid emergency guide built with Kotlin. It provides step-by-step instructions for common emergencies, Kannada and English labels, Text-to-Speech audio guidance, and a simulated offline hospital finder.

## Features

- 20 offline emergency guides stored in `app/src/main/assets/emergencies.json`
- Kannada and English emergency titles
- Step-by-step first-aid instructions
- Do's and Don'ts for each emergency
- Audio Mode using Android Text-to-Speech
- Simulated hospital and ambulance contact list
- Android XML layouts with RecyclerView screens

## Open in Android Studio

1. Open this folder in Android Studio.
2. Let Gradle sync download Android dependencies.
3. Run the app on an emulator or Android device.

## Main Files

- `app/src/main/java/com/example/prathamchikitse/MainActivity.kt`
- `app/src/main/java/com/example/prathamchikitse/EmergencyDetailActivity.kt`
- `app/src/main/java/com/example/prathamchikitse/HospitalFinderActivity.kt`
- `app/src/main/java/com/example/prathamchikitse/TTSManager.kt`
- `app/src/main/assets/emergencies.json`
- `app/src/main/assets/hospitals.json`
