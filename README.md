# SharedCart — Kotlin Multiplatform Sample

A small shopping list app designed to share business logic and Compose UI across Android and iOS. It demonstrates immutable data, duplicate validation, completion tracking and a platform-specific expect/actual declaration.

**Status: initial source implementation. Android build, iOS host integration and tests not yet verified.**

```mermaid
flowchart TD
 A[Android Activity] --> U[Shared Compose UI]
 I[iOS SwiftUI host] --> U
 U --> B[Common ShoppingList business logic]
 U --> E[expect platformName]
 E --> AA[Android actual]
 E --> IA[iOS actual]
```

## Modules

| Path | Purpose |
| --- | --- |
| shared/commonMain | ShoppingList reducer, shared Compose UI, platform declaration |
| shared/androidMain | Android implementation |
| shared/iosMain | iOS implementation and ComposeUIViewController |
| shared/commonTest | Duplicate, trim, toggle and remove tests |
| androidApp | Native Activity hosting common UI |
| iosApp | SwiftUI host source; Xcode project setup is pending |

The list is held in memory and is not persisted across app restarts.

## Android setup

Install JDK 17, SDK 35 and Gradle 8.9. Configure a local Gradle installation (the wrapper is not yet generated).

```sh
gradle :androidApp:assembleDebug
gradle :shared:testDebugUnitTest
```

## iOS setup (macOS + Xcode)

For a compatible simulator, build the Kotlin framework:

```sh
gradle :shared:linkDebugFrameworkIosSimulatorArm64
```

Create a new SwiftUI iOS application in Xcode, include `iosApp/SharedCartApp.swift` as its entry point, and link the generated static Shared framework for the target architecture. Use `linkDebugFrameworkIosArm64` for a physical device. Framework search paths and signing depend on Xcode setup.

**TODO:** Create and commit a verified Xcode host project and automate framework integration. The Swift source is provided, but a ready-to-run Xcode project is not included.

## Next steps

- [ ] Build Android and execute common tests.
- [ ] Link and run the SwiftUI host on iOS.
- [ ] Verify shared UI and list behavior on both platforms.
- [ ] Add real screenshots and persistent local storage.

MIT licensed. Original personal learning project.
