# Fortune Kookie - TODO

## Project Setup
- [x] ~~Create custom agent file for Android planning~~
- [x] ~~Create implementation plan document~~
- [x] ~~Initialize Android project structure (Gradle + Kotlin + Compose)~~
- [x] ~~Configure package name and app metadata~~
- [x] ~~Configure minSdk/targetSdk and compile options (Kotlin/JDK 17)~~
- [x] ~~Generate Gradle wrapper files (`gradlew`, `gradlew.bat`, `gradle/wrapper/*`)~~
- [ ] Install Android SDK and set `local.properties` (`sdk.dir=...`)

## Dependencies / Libraries
- [x] ~~Add Jetpack Compose BOM and UI dependencies~~
- [x] ~~Add Activity Compose + Lifecycle ViewModel Compose~~
- [x] ~~Add Room runtime + KTX + KSP compiler~~
- [x] ~~Add Coroutines dependencies~~
- [x] ~~Add unit test dependencies (JUnit, Mockito, Room testing)~~
- [x] ~~Add androidTest dependencies (AndroidX test + Compose UI test + Espresso)~~

## Data Layer (Room)
- [x] ~~Create `FortuneEntity` table~~
- [x] ~~Create `FortuneDao` with random fortune query~~
- [x] ~~Create `FortuneDatabase`~~
- [x] ~~Add first-run seeding with 100 fortune records~~

## UI + Behavior (Compose)
- [x] ~~Build one-page layout with centered cookie image~~
- [x] ~~Implement state machine (`WHOLE`, `BROKEN`, `REVEALED`)~~
- [x] ~~Show broken cookie + paper slip on break action~~
- [x] ~~Reveal fortune text on second click~~
- [x] ~~Add top menu actions: New fortune / Break the cookie / Exit app~~

## Testing
- [x] ~~Add ViewModel unit tests for state transitions~~
- [x] ~~Add repository/seeder tests~~
- [x] ~~Add Compose UI tests for user flow~~
- [x] ~~Run `./gradlew test`~~
- [ ] Run `./gradlew connectedAndroidTest`
- [ ] Connected device/emulator required for `connectedAndroidTest` (command executed, no connected devices)

## Version Control
- [x] ~~Add `.gitignore` for Android/Kotlin/Gradle~~
- [x] ~~Initialize git repository~~
- [ ] Create first commit (after scaffold)

## Documentation
- [x] ~~Add final report in source with completion summary~~
- [x] ~~Update TODO with crossed-out completed tasks after each milestone~~
