plugins {
    id("com.android.application")
    id("kotlin-android")
    // The Flutter Gradle Plugin must be applied after the Android and Kotlin Gradle plugins.
    id("dev.flutter.flutter-gradle-plugin")
}

android {
    namespace = "com.example.lincon_sculpture_trial"
    compileSdk = 35  // Updated to latest stable version
    ndkVersion = "27.0.12077973"  // Explicitly set to required NDK version

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17  // Updated from 11 to 17
        targetCompatibility = JavaVersion.VERSION_17  // Updated from 11 to 17
    }

    kotlinOptions {
        jvmTarget = JavaVersion.VERSION_17.toString()  // Updated from 11 to 17
    }

    defaultConfig {
        applicationId = "com.example.lincon_sculpture_trial"
        minSdk = 21  // Can be set explicitly or keep flutter.minSdkVersion if defined in flutter.gradle
        targetSdk = 34  // Updated to latest stable version
        versionCode = 1  // Can be set explicitly or keep flutter.versionCode
        versionName = "1.0"  // Can be set explicitly or keep flutter.versionName
    }

    buildTypes {
        release {
            // TODO: Add your own signing config for the release build.
            // Signing with the debug keys for now, so `flutter run --release` works.
            signingConfig = signingConfigs.getByName("debug")
            isMinifyEnabled = true
            proguardFiles(getDefaultProguardFile("proguard-android.txt"), "proguard-rules.pro")
        }
    }
}

flutter {
    source = "../.."
}

dependencies {
    // Add core Kotlin library if needed
    implementation("org.jetbrains.kotlin:kotlin-stdlib-jdk8:1.9.20")
}