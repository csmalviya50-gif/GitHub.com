import java.util.Properties

plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

// Release signing settings come from android/keystore.properties (not committed).
// Copy keystore.properties.example to keystore.properties and fill it in.
// If that file is missing, release builds are left unsigned.
val keystorePropsFile = rootProject.file("keystore.properties")
val keystoreProps = Properties().apply {
    if (keystorePropsFile.exists()) keystorePropsFile.inputStream().use { load(it) }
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

    signingConfigs {
        create("release") {
            if (keystorePropsFile.exists()) {
                storeFile = rootProject.file(keystoreProps.getProperty("storeFile"))
                storePassword = keystoreProps.getProperty("storePassword")
                keyAlias = keystoreProps.getProperty("keyAlias")
                keyPassword = keystoreProps.getProperty("keyPassword")
            }
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            if (keystorePropsFile.exists()) {
                signingConfig = signingConfigs.getByName("release")
            }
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

// kotlin-stdlib-jdk8 is an empty, deprecated facade since Kotlin 1.8 (its code
// lives in kotlin-stdlib). Excluding it avoids a dependency that some mirrors lack.
configurations.all {
    exclude(group = "org.jetbrains.kotlin", module = "kotlin-stdlib-jdk8")
}

dependencies {
    implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.activity:activity-ktx:1.9.2")
}
