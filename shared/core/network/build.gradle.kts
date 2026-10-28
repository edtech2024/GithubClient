plugins {
    id("com.android.library")
    kotlin("android")
    alias(libs.plugins.ksp)
}

android {
    namespace = "com.example.githubclient.core.network"
    compileSdk = 36
    defaultConfig { minSdk = 24 }
}

dependencies {
    implementation(project(":shared:core:domain"))
    implementation(libs.ktor.client.core)
    implementation(libs.ktor.client.android)
    implementation(libs.ktor.client.content.negotiation)
    implementation(libs.ktor.client.auth)
    implementation(libs.ktor.client.logging)
    implementation(libs.ktor.serialization.kotlinx.json)
    implementation(libs.kotlinx.atomicfu)
    implementation(libs.koin.annotations)
    ksp(libs.koin.ksp.compiler)
}
