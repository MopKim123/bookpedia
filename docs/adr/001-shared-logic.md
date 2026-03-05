# ADR 001: Adopt Kotlin Multiplatform (KMP) for shared logic

Status: Proposed  
Date: 2026-02-09  
Authors: Raymond Anthony Aya‑ay, Joachem Trinidad

## Context

We’re building mobile clients for Passnize on Android and iOS. Our team knows Kotlin well, and we want to avoid duplicating business logic, validation, serialization, and networking code across both platforms. The goal is faster feature parity, consistent behavior, and a single language for shared logic, while keeping native, platform-appropriate UIs.

Forces:
- Team skillset: strong Kotlin experience; limited Swift-only experience.
- Need for consistent business rules, validation, and test coverage across Android and iOS.
- Desire to maximize code reuse while still allowing platform-specific UI and integrations.
- Tooling maturity for Kotlin on JVM (Android) and Kotlin/Native (iOS) is sufficient for our needs.

## Decision

We will adopt Kotlin Multiplatform (KMP) to share core application concerns between Android and iOS:

- Put domain models, use-cases, business rules, validation, serialization, shared formatters, and UI-facing state into KMP modules.
- Where it makes sense, provide networking and persistence abstractions in KMP and implement platform-specific adapters for storage or network integrations.
- Integrate KMP modules into Android via Gradle and into iOS using a chosen distribution approach (XCFramework, CocoaPods, or Swift Package Manager). Extend CI pipelines to build and publish KMP artifacts for both platforms.
- Adopt an incremental migration: start by sharing pure domain logic and models, then expand to state holders and abstractions for networking/persistence as we gain confidence.

## Rationale

- Code reuse: Centralizing core logic reduces duplicated effort and the chance of divergent behavior between platforms.
- Single source of truth: Fixes and tests applied in shared modules benefit both apps immediately.
- Team productivity: Leveraging our existing Kotlin expertise reduces context switching and speeds development.
- Testing and quality: Shared unit tests in KMP give better coverage and fewer platform-specific bugs.
- Low-risk rollout: Starting with non-UI modules keeps disruption and learning overhead small.

Technical fit:
- Kotlin tooling (Gradle, kotlinx libraries) matches our skills and integrates with mobile build pipelines.
- Mature multiplatform libraries (kotlinx.serialization, Ktor, SQLDelight or equivalents) cover common needs.
- CI can be extended to produce artifacts consumable by Android and iOS.

## Alternatives considered

- Full native (Kotlin on Android, Swift on iOS)
    - Pros: fully idiomatic on each platform.
    - Cons: duplicated business logic, slower feature parity, and more maintenance.
- Shared REST/SDK approach (generate language-specific SDKs from OpenAPI)
    - Pros: clear API boundaries and language-specific clients.
    - Cons: complex domain logic and tests still get duplicated; generation can be brittle for advanced cases.
- Other cross-platform frameworks (Flutter, React Native)
    - Pros: single stack for UI and logic.
    - Cons: different languages/toolchains that don’t use our Kotlin expertise, increasing retraining and friction.

## Assumptions & constraints

- Team will learn and maintain Kotlin/Native and Kotlin/JVM build knowledge.
- CI pipelines will be updated to build and publish KMP artifacts for Android and iOS.
- We will choose and document an iOS integration strategy (XCFramework / CocoaPods / SPM) early.
- Performance, binary size, and interop requirements for iOS and Android are acceptable for KMP modules.
- Required third-party libraries are available with multiplatform support or have reasonable platform fallbacks.

## Status

Proposed

## Consequences

Positive:
- Faster feature parity and fewer cross-platform behavior bugs.
- Less duplicated testing and maintenance for core logic.
- Easier onboarding for Kotlin-oriented developers across both mobile clients.

Risks / Negative:
- More build complexity: multiplatform builds, Kotlin/Native toolchain, and artifact publishing.
- Library gaps or platform-specific edge cases may still require native implementations.
- Debugging across Kotlin/Native and Swift boundaries can be harder.
- Additional CI and release work to produce iOS-compatible artifacts.