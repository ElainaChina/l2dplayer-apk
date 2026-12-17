plugins {
    id("com.android.application")
}

android {
    namespace = "com.elaina.l2dplayer"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.elaina.l2dplayer"
        minSdk = 26
        targetSdk = 35
        versionCode = 1
        versionName = "0.1"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
            signingConfig = signingConfigs.getByName("debug")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    androidResources {
        noCompress += listOf("js", "html", "json", "wav")
    }
}
