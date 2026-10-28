# Core Domain Module

## 🎯 Responsibility
This module serves as a sterile public contract layer for the entire application. It contains core business entities, platform-agnostic models, app dispatchers, and error mapping rules.

## 🛡️ Architectural Constraints
- **0% Framework Dependencies**: Strictly prohibited from importing any third-party framework libraries (`io.ktor.*`, `androidx.room.*`) or Android SDK components (`android.*`, `android.os.*`).
- **Immutability Enforcement**: All domain models and MVI state representations must be fully immutable Kotlin data classes.
- Verified automatically via `Konsist` static architecture linter on pure JVM execution loop.
