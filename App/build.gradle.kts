plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.nxr1k.client"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.nxr1k.client"
        minSdk = 23
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }
}
