plugins {
    id("com.android.application")
    // Kotlin is compiled by AGP's built-in Kotlin support: no Kotlin Gradle Plugin to apply.
    // The Flutter Gradle Plugin must be applied after the Android Gradle plugin.
    id("dev.flutter.flutter-gradle-plugin")
}

val versions_buildTools: String = "37.0.0"
val versions_minSdk: Int = 24
val versions_compileSdk: Int = 37
val versions_ndk: String = "29.0.14206865"

android {
    namespace = "com.example.sample"
    compileSdk = versions_compileSdk
    buildToolsVersion = versions_buildTools
    ndkVersion = versions_ndk

    defaultConfig {
        applicationId = "com.example.sample"
        minSdk = versions_minSdk
        versionCode = 1
        versionName = "1.0"
    }

    compileOptions {
        isCoreLibraryDesugaringEnabled = true
        sourceCompatibility = JavaVersion.toVersion(17)
        targetCompatibility = JavaVersion.toVersion(17)
    }

    buildTypes {
        release {
            signingConfig = signingConfigs.getByName("debug")
        }
    }
}

kotlin {
    compilerOptions {
        jvmTarget = org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17
    }
}

dependencies {
    coreLibraryDesugaring("com.android.tools:desugar_jdk_libs:2.1.5")
}
