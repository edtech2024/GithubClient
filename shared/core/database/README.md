# Core Database Module

## 🎯 Responsibility
Provides platform-agnostic abstract contracts for Jetpack Room KMP multiplatform data persistence layer.

## 🧱 Pattern Design
- **DatabaseProvider**: Implements cross-platform `expect/actual` abstraction to build `RoomDatabase` instances natively using proper filesystem sandbox allocation hooks.
- Automatically handles native path allocation (`NSDocumentDirectory` targeting under iOS platforms and Application Context target sandbox directories under Android OS targets).
- Configured with destroyed migration fallback options to secure high developer engineering velocity during architectural iterations.
