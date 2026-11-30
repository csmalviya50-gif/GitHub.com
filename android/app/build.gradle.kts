plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.example.battleroyale"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.example.battleroyale"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = "17"
    }

    // The game lives in one place: game/pubg/index.html. The app packages
    // that folder as its assets, so there is no second copy to keep in sync.
    sourceSets {
        getByName("main") {
            assets.srcDirs("../../game/pubg")
        }
    }
}

dependencies {
    implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.activity:activity-ktx:1.9.2")
}
