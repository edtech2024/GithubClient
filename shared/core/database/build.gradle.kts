plugins {
    id("com.android.library")
    kotlin("android")
}

android {
    namespace = "com.example.githubclient.core.database"
    compileSdk = 36
    defaultConfig { minSdk = 24 }
}

dependencies {
    implementation(libs.androidx.room.runtime)
}
