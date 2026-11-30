plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.ducthang.tuoch"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.ducthang.tuoch"
        minSdk = 27
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }
}
