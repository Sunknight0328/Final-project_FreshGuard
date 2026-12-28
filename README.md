# FreshGuard for Android

A native Kotlin prototype for managing groceries on one device. Add a batch with an expiry date, see what is due in the next 72 hours and remove items as you use them. Room stores the inventory locally.

## Try the workflow

1. Add milk with tomorrow's date and rice with a date next month.
2. Open **Home**. The count should show two items and the expiry list should show only milk.
3. Go to **List**. Both entries should appear in date order. Tap one to confirm or cancel removal.

## Implementation

- [IngredientDao](app/src/main/java/com/freshguard/app/data/dao/IngredientDao.kt) defines ordered queries and publishes changes through LiveData.
- The [repository](app/src/main/java/com/freshguard/app/data/repository/IngredientRepository.kt) calculates a 72-hour window. The [home view model](app/src/main/java/com/freshguard/app/ui/home/HomeViewModel.kt) exposes this list separately from the count of all items.
- The date picker stores the end of the chosen local day. [Unit tests](app/src/test/java/com/freshguard/app/IngredientTest.kt) cover already-expired entries and both ends of the window.

## Build

Use a local Gradle 8.11.1 installation, JDK 17 or 21 and Android SDK Platform 35. Set `ANDROID_HOME` to the SDK location. The minimum device version is Android 12.

```sh
gradle testDebugUnitTest assembleDebug
```

The debug build and both JVM tests passed locally. Device behavior is unverified. The time window is calculated when the view model is created and can become stale during a long session. OCR, cloud sync and scheduled notifications remain disabled. The app does not need a backend.

This portfolio version restores the build configuration and adds confirmation before removal, expiry tests and documentation with AI assistance. The [React and Capacitor version](https://github.com/Sunknight0328/FreshGuard_v22) is a separate implementation.
