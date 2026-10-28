# GithubClient

A production-grade, multi-module mobile GitHub client architected on top of Kotlin Multiplatform (KMP-Ready Native Android) templates using BigTech industry standards.

## 🏛️ Technical System Status (Stage 1)
- **Multi-Module Architecture**: Fully decentralized architecture spanning 6 compact Gradle modules with strict layer encapsulation using public `api` contracts and internal `impl` packages.
- **Sterile Domain**: Core business logic is isolated within the `:shared:core:domain` module, maintaining 0% imports of `android.*` platform-dependent frameworks.
- **Network Infrastructure**: High-performance network engine built on Ktor Client inside `:shared:core:network`, featuring lazy token injection and thread-safe processing.
- **Automated Quality Gates**: Implemented static architecture linting using the `Konsist` framework running on pure JVM alongside automated GitHub Actions CI validation workflows.

## 🛠️ Build Configuration & Tech Stack
- **Minimum Android SDK**: 24 (Android 7.0 Nougat)
- **Compile / Target Android SDK**: 36 (Android 16)
- **Java / Kotlin Toolchain**: JVM 17 / Kotlin 2.0.20
- **Core Dependencies**: Ktor Client, Jetpack Room KMP, Koin K2 Compiler Plugin, Konsist framework.
