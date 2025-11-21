// Top-level build file where you can add configuration options common to all sub-projects/modules.

buildscript {
    repositories {
        google()
        mavenCentral()
    }
    dependencies {
        // Plugin dùng để kết nối Firebase
        classpath("com.google.gms:google-services:4.3.15")
    }
}

plugins {
    // Plugin cơ bản cho Android project
    id("com.android.application") version "8.2.0" apply false
    id("org.jetbrains.kotlin.android") version "1.9.0" apply false
}
