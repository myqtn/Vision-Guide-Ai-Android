
plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.visionguide.ai"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.visionguide.ai"
        minSdk = 26
        targetSdk = 28
        versionCode = 1
        versionName = "1.0"
    }
}
