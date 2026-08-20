# Android CI/CD & Testing Template

Reusable release automation, security hardening, and Flow/Turbine test baseline for Kotlin Android projects.

## Included Pieces
- `.github/workflows/android-ci.yml`: Concurrency-cancelled PR test workflow + gated Play release hook
- `fastlane/Fastfile` & `fastlane/Appfile`: Env-driven signing and Play Internal track lane (zero committed secrets)
- `config/proguard-rules.pro`: Log stripping + Retrofit/Serialization keep directives
- `config/network_security_config.xml`: Cleartext disabled + SPKI pin-set baseline
- `src/`: Minimal Flow + Turbine unit test starter runnable via `./gradlew test`
