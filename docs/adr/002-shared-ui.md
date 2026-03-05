# ADR 002: Adopt Compose Multiplatform (CMP) for shared mobile UI components

Status: Proposed  
Date: 2026-02-09  
Authors: Raymond Anthony Aya‑ay, Joachem Trinidad

## Context

We’re building Passnize mobile apps for Android and iOS. Our team has strong Kotlin and Android UI experience but limited hands-on with Jetpack Compose. We want to cut down on duplicate UI work, move faster toward a consistent experience across platforms, and keep UI development aligned with our Kotlin-first approach where it makes sense.

Forces:
- Team skillset: solid Kotlin and Android UI knowledge; less SwiftUI-only experience.
- Desire for a shared component library and consistent look-and-feel across apps.
- Need to respect platform-native UX, accessibility, and performance expectations on iOS.
- Maturity trade-offs: Compose on Android is stable; Compose Multiplatform (CMP) for iOS is usable but less mature and needs Kotlin/Native interop considerations.
- Adoption cost: time for the team to learn Compose idioms and CMP integration patterns.

## Decision

Adopt Compose Multiplatform (CMP) for reusable UI components where it clearly helps, and fall back to native UI when platform-specific behavior, performance, or UX expectations demand it.

Concrete points:
- Create a shared design-system library in CMP containing common components (buttons, typography, form inputs), theming, and UI helpers.
- Wrap platform-specific behavior behind adapters so shared components can surface native semantics (keyboard handling, accessibility labels, platform input quirks).
- Deliver CMP UI to iOS using one of the supported distribution approaches (XCFramework, CocoaPods, or SPM) and provide a small, Swift-friendly API surface for embedding.
- Implement screens that need strict native behavior (deep system integrations, very custom gestures, high-performance paths) in SwiftUI/UIKit and connect them to shared Kotlin state when appropriate.
- Scope this to our Android and iOS mobile apps only.

## Rationale

- Reuse and consistency: a shared component library reduces duplicated work and drift between platforms.
- Keeps Kotlin-first momentum: CMP lets us reuse KMP domain and state layers and write UI in Kotlin where beneficial.
- Economical learning curve: our Android UI experience shortens the ramp-up time compared to adopting an entirely different framework or language.
- Pragmatic: we can pick the right tool per screen—shared components where it fits, native where it doesn’t.

Technical fit:
- CMP supports declarative Kotlin UI for Android and iOS (via Kotlin/Native) and integrates with KMP state.
- Interop patterns exist to embed CMP in iOS apps with a thin, Swift-friendly surface.
- CMP pairs naturally with our planned shared domain/state modules.

## Alternatives considered

- Fully native UI (Compose/Android + SwiftUI/iOS)
    - Pros: fully idiomatic on each platform, minimal interop complexity.
    - Cons: duplicated component work, slower visual parity, higher long-term maintenance.
- Shared logic only (KMP) with native UI on each platform
    - Pros: simpler iOS integration and lower initial risk.
    - Cons: misses chance to share UI components and styling.
- Other cross-platform UI frameworks (Flutter, React Native)
    - Pros: single stack for UI and logic.
    - Cons: different language and toolchain, loses Kotlin ecosystem benefits and requires retraining.

## Assumptions & constraints

- The team will invest time to learn Compose and CMP best practices.
- We accept controlled experimental risk while piloting CMP on iOS.
- CI will be extended to build and publish iOS-compatible CMP artifacts (XCFramework/CocoaPods/SPM).
- Design and accessibility conventions will be defined up front so shared components meet cross-platform requirements.

## Status

Proposed

## Consequences

Positive:
- Faster delivery of shared components and more consistent UX across platforms.
- Less duplicated styling and UI logic to maintain.
- Better alignment between shared business logic (KMP) and UI code when appropriate.

Risks / Negative:
- Learning curve and upfront effort to adopt Compose and CMP patterns.
- iOS interop and maturity may require engineering work to meet performance, binary-size, and integration expectations.
- Some UIs will still need native implementations or adaptation.
- Debugging and Kotlin ↔ Swift integration can be more complex.
