// Watch Face Format (WFF) watch face for JugglucoNG.
//
// This is a resource-only bundle: it contains no code at all (see
// android:hasCode="false" in the manifest), just the watch face document,
// its metadata and the preview image. Play requires the watch face to live in
// its own bundle, separate from the Wear OS app that provides the logic.
plugins {
    id("com.android.application") version "9.3.2"
}

android {
    enableKotlin = false
    namespace = "tk.glucodata.watchface.pure"
    compileSdk = 36

    defaultConfig {
        applicationId = "tk.glucodata.watchface.pure"
        // Watch Face Format version 4 needs Wear OS 6 (API 36).
        minSdk = 36
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"
    }

    buildTypes {
        release {
            // Resources must never be shrunk away, the watch face document
            // refers to them by name only.
            isShrinkResources = false
            signingConfig = signingConfigs.getByName("debug")
        }
    }

    buildFeatures {
        buildConfig = false
        resValues = false
    }
}
