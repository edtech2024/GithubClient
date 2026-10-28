plugins {
    id("com.android.library")
    kotlin("android")
}

android {
    namespace = "com.example.githubclient.core.domain"
    compileSdk = 36
    defaultConfig { minSdk = 24 }
}

dependencies {
    implementation(libs.kotlinx.coroutines.core)
    testImplementation(libs.konsist)
}
