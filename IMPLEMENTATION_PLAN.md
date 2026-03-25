# Fortune Kookie (Android) - Implementation Plan

## 1) Project Goal
Build a simple one-screen Android app in Kotlin using Jetpack Compose.

User flow:
1. App opens with a whole fortune cookie image centered on screen.
2. User chooses **Break the cookie** (menu) or taps cookie to break it.
3. Cookie image changes to broken cookie + paper slip visible.
4. User taps again to reveal a random fortune text.
5. User chooses **New fortune** to reset and draw another random fortune.
6. User chooses **Exit app** to close the app.

## 2) Technical Stack
- Kotlin
- Android SDK (minSdk 24+, target latest stable)
- Jetpack Compose (UI)
- Room (SQLite persistence)
- Kotlin Coroutines + Flow
- JUnit + Mockito/Kotlin + AndroidX test libs

## 3) Proposed Architecture
- Pattern: MVVM
- Layers:
  - `data`: Room database, DAO, entity, repository
  - `domain` (optional lightweight): use-cases for random fortune fetch/reset
  - `ui`: Compose screen + ViewModel + UI state

### Core State Model
- `cookieState`: `WHOLE`, `BROKEN`, `REVEALED`
- `currentFortuneText: String?`
- `isPaperVisible: Boolean`

### Interaction Rules
- On first click when `WHOLE` -> transition to `BROKEN`, paper becomes visible, text hidden.
- On click when `BROKEN` -> set `REVEALED`, text shown.
- On `New fortune` -> select new random fortune from Room and reset to `WHOLE`.
- On `Break the cookie` -> force transition to `BROKEN`.
- On `Exit app` -> finish activity.

## 4) Data Design (Room)
### Entity
- `FortuneEntity`
  - `id: Int` (Primary key)
  - `text: String`

### DAO
- `insertAll(fortunes: List<FortuneEntity>)`
- `count(): Int`
- `getRandomFortune(): FortuneEntity`

### Seed Strategy
- Seed exactly 100 fortunes on first app launch if table is empty.
- Use deterministic IDs `1..100`.

## 5) UI Design (One Page)
- Centered cookie image (`whole` or `broken`) and slip image.
- Fortune text area shown only in `REVEALED`.
- Top app bar menu actions:
  - `New fortune`
  - `Break the cookie`
  - `Exit app`

## 6) Dependencies and Installation
Add to Gradle (Kotlin DSL):
- Compose BOM + UI libs
- Lifecycle ViewModel Compose
- Activity Compose
- Room runtime, KTX, compiler (KSP)
- Coroutines core/android
- Test libraries:
  - JUnit4
  - Mockito core + Mockito Kotlin
  - AndroidX test core/ext junit/espresso
  - Compose UI testing
  - Room testing

Install/verify tools in VS Code terminal:
1. Android SDK + platform tools
2. JDK 17
3. Gradle wrapper (`./gradlew`)
4. Android Emulator (optional)

## 7) Suggested Package Layout
- `app/src/main/java/.../MainActivity.kt`
- `app/src/main/java/.../ui/FortuneKookieScreen.kt`
- `app/src/main/java/.../ui/FortuneKookieViewModel.kt`
- `app/src/main/java/.../data/local/FortuneEntity.kt`
- `app/src/main/java/.../data/local/FortuneDao.kt`
- `app/src/main/java/.../data/local/FortuneDatabase.kt`
- `app/src/main/java/.../data/FortuneRepository.kt`
- `app/src/main/java/.../data/FortuneSeeder.kt`

## 8) Test Plan
### Unit Tests
- Repository random retrieval and empty handling.
- ViewModel state transitions:
  - Whole -> Broken
  - Broken -> Revealed
  - New fortune resets state
- Seeder inserts 100 items only when empty.

### Instrumented/UI Tests
- Initial screen shows whole cookie.
- Break action updates image/state.
- Second click reveals text.
- Menu actions trigger expected behavior.

## 9) Build and Run in VS Code
- `./gradlew clean test`
- `./gradlew connectedAndroidTest` (with emulator/device)
- `./gradlew assembleDebug`

## 10) Definition of Done
- One-screen Compose app behavior matches spec.
- 100 fortunes seeded and random selection works.
- Menu actions implemented.
- Unit tests pass.
- Git initialized and `.gitignore` configured.
- TODO and final report files are present and updated.
