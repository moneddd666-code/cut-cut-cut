# cut cut cut — 0.1.0-alpha

Offline Android motion editor prototype, Kotlin 2.0.21, API 29–34. Original code; MIT.

## Build
Install Android Studio, Android SDK Platform 34, JDK 17 and Gradle 8.7. Open the root folder as a Gradle project and sync. Or run `gradle :app:assembleDebug` from the root. APK output: `app/build/outputs/apk/debug/app-debug.apk`. Gradle wrapper is not included; use installed Gradle 8.7 (or generate it with `gradle wrapper --gradle-version 8.7`). Build dependencies require initial downloads, but the installed app declares no network permission. CI configuration uses Gradle 8.7.

## Prototype workflow
Create a project, choose canvas ratio, use + layer to import media or add text/shape, select a layer in the list, seek with the slider, enter transform values, add keys at different times, trim/split, undo/redo. Projects are saved locally. Video preview is approximate keyframe scrubbing; audio assets are imported but not played. This is not a complete video editor yet: no MP4 export, effects, GL pipeline, audio mix, drag timeline, or full tests. Native Android Views/Canvas deliberately stand in for the future Compose/GLES pipeline. No build or device tests have been run in the authoring environment.

See FEATURES.md and SPEC.md before further development.
