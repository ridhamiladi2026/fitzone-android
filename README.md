# FitZone – Android Fitness App

A native Android fitness app written in Kotlin with XML layouts. It covers onboarding, sign-in, workouts, a training schedule, progress tracking and a user profile.

## Screens

- Splash and onboarding
- Login and registration
- Home, Workouts, Schedule, Progress and Profile (bottom navigation with Fragments)
- Exercise details

## Tech stack

- **Language:** Kotlin
- **UI:** XML layouts, ConstraintLayout, RecyclerView, Fragments, ViewBinding
- **Responsive:** tablet layouts (`sw600dp`)
- **Min SDK:** 26 (Android 8.0)

This first version focuses on the presentation layer and uses static sample data.

## Project structure

```
app/src/main/java/com/fitzone/app/
├── data/   Exercise model and sample data
└── ui/     Activities, Fragments and the RecyclerView adapter
```

## Run

Open the project in Android Studio and run the `app` configuration on an emulator or device.

## Author

Ridha Miladi – [LinkedIn](https://linkedin.com/in/ridha-miladi-294214271)
