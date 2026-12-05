# Study with Love — Compose migration

## Safety rules
- This branch is an isolated migration workspace. Do not merge it into `main` until the migrated app has passed build, lint, functional, data-preservation, and install/update checks.
- Keep the existing Java implementation and its persistence formats during the transition.
- Migrate one feature at a time behind an explicit navigation/integration boundary.
- Do not change applicationId, signing configuration, Room schema, SharedPreferences keys, Firebase configuration, notification receivers, widget providers, or updater behavior as part of visual migration without a separate compatibility plan.
- Keep the current minimum SDK (23) unless a documented feature requires a change.

## Current baseline
- Android Gradle Plugin: 8.7.3
- Gradle workflow: 8.9
- Java target: 17
- Existing app: Java Android Views
- Existing applicationId: com.studywithlove.app
- Existing version: 5.318 (code 427)

## Migration foundation
- Kotlin Android plugin 2.0.21
- Kotlin Compose compiler plugin 2.0.21
- Compose BOM 2024.12.01
- Material 3, Compose UI, Activity Compose
- Shared color tokens and reusable glass-style surfaces in
  `app/src/main/java/com/studywithlove/app/design/StudyWithLoveDesignSystem.kt`

## Planned sequence
1. Compile-only Compose foundation and design tokens.
2. Preview/demo host and navigation shell without replacing production launch flow.
3. Migrate the home screen and navigation.
4. Migrate feature screens individually: statistics, planner, diary, achievements, English, quiz, atmosphere, settings.
5. Integrate existing Java services, Room database, SharedPreferences, Firebase, notifications, widgets, AI and updater.
6. Validate data continuity and run full regression checks before considering a production merge.

## Visual direction
Premium blue/lilac visual language; translucent layered cards, soft gradient lighting, precise highlights, custom 3D-rendered artwork, coherent typography, accessible contrast, reduced-motion support, and theme-aware tokens. A translucent card is not claimed to be true backdrop blur until a tested backdrop blur implementation is integrated on supported Android versions with a fallback for older devices.
