# Study with Love — architecture refactor plan

## Audit findings (compose-migration branch)
- `MainActivity.java` is reported by the Git tree as 801,168 bytes.
- The retrieved source contains 7,468 lines and approximately 234 method declarations.
- It contains the Activity plus many nested custom views/drawables and feature implementations.
- This confirms a large Activity/feature monolith. It does not, by itself, prove that networking, persistence and every business rule are all implemented in this one file.
- Several responsibilities already exist as separate classes: updater, AI tutor activity, timer service/controller, Room entities/DAOs/database, reminder/boot receivers, widget and tile services, theme palette, mistake store, and chart renderer.

## Target architecture

Keep one Android application and migrate incrementally. Do not introduce a multi-module Gradle conversion in the first pass; package boundaries are safer while the app is still being stabilized.

### Presentation
- `presentation/navigation`: app destinations and navigation contracts.
- `presentation/home`, `statistics`, `planner`, `diary`, `achievements`, `english`, `quiz`, `atmosphere`, `settings`: Compose screens and screen state.
- Each screen receives immutable UI state and emits user intents. Screens must not depend on `MainActivity`.

### ViewModels
- One ViewModel per feature or cohesive flow.
- ViewModels expose observable state (StateFlow) and accept intents.
- ViewModels do not hold Android Views or Activity references.
- Lifecycle-aware collection in Compose.

### Domain
- Pure Kotlin models and use cases for study sessions, goals, streaks, quiz scoring, English vocabulary/review, statistics aggregation, reminders and achievements.
- Business rules must be testable without Android UI classes.

### Data
- Repositories own access to Room, SharedPreferences/DataStore, Firebase and remote AI services.
- Preserve existing Room database name, entity/table definitions, migrations, SharedPreferences keys and updater contracts.
- Wrap existing Java services first; replace implementations only after parity tests.

### Platform / services
- Keep receivers, foreground timer service, widget/tile providers, notification scheduling and APK updater as Android platform adapters.
- UI communicates through repositories/use cases, not by directly manipulating these classes.

### Design system
- `designsystem/theme`: colors, typography, shapes, spacing and theme mapping.
- `designsystem/components`: glass cards, gradient controls, progress indicators, reusable navigation.
- `designsystem/illustrations`: authored vector/bitmap 3D artwork and animation assets.
- True backdrop blur must be implemented and verified separately, with a fallback for API 23–30; translucent gradients alone must not be described as backdrop blur.

## Migration order
1. Compile the Compose foundation while the legacy Activity remains the launcher.
2. Add a Compose preview/demo host, not yet connected to production navigation.
3. Extract pure domain rules from MainActivity in small, behavior-preserving commits; add unit tests for each extraction.
4. Introduce repository interfaces and adapters around existing Room/preferences/services.
5. Add ViewModels for one feature at a time.
6. Migrate the home/navigation shell, then feature screens individually.
7. Compare old/new behavior, persisted data, notifications, widgets, Firebase and updater behavior.
8. Switch the launcher only after all required screens and regression checks pass.

## Non-negotiable safeguards
- Never rewrite the whole Activity in one commit.
- Never delete a legacy implementation until the replacement is verified.
- No changes to applicationId, signing key, database schema, preference keys, notification IDs, deep links or release updater contract without a dedicated migration and compatibility check.
- Keep production `main` unchanged until the migration branch is fully validated and explicitly ready for review.
- Build + Android Lint after each structural Gradle or source change; run unit tests for extracted domain logic.
