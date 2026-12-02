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
        // Watch Face Format version 1 needs Wear OS 4 (API 33). Keeping the
        // floor this low is what makes the face show up on Wear OS 5.x too:
        // a higher minSdk makes the package install as a plain app at best, or
        // fail with INSTALL_FAILED_OLDER_SDK.
        minSdk = 33
        targetSdk = 36
        versionCode = 2
        versionName = "1.0.1"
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
