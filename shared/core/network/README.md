# Core Network Module

## 🎯 Responsibility
Implements the global low-level networking infrastructure on top of the Ktor Client engine.

## ⚙️ Engineering Features
- **HttpClientBuilder**: Centralized builder parameterized with lazy functional suspending lambdas to resolve token providers without multi-threaded deadlocks or Koin graph race conditions.
- **Security Compliance**: Automated token masking plugin configured via `sanitizeHeader` to intercept `Authorization` headers and replace sensitive plain-text JWT tokens with `***` inside Logcat traces.
- **Structured Concurrency**: Network handlers ensure a full pass-through of `CancellationException` to prevent background thread memory leaks when closing presentation UI components.
