# android-code-challenge
This repo is for the Android coding interview for new developers :)

# League Mobile Challenge — Kotlin solution

## Summary
This is a Kotlin implementation of the League mobile challenge.  
The app loads an API key, fetches posts and users, and displays merged post+user items in a Compose UI.

## Project structure (high level)
- `app/src/main/java/...` — app code (Activity, ViewModel, Composables)
- `app/src/main/java/.../data` — API/Repository/Models
- `app/src/test` — unit tests (ViewModel, Repository business logic)
- `app/src/androidTest` — instrumented UI tests (Compose)

## Requirements satisfied
- Implemented in Kotlin
- Unit tests for ViewModel and repository logic
- Retrofit client with timeout and retry configuration
- DI via Hilt
- Clear error handling and UiState sealed class for status

## Build & run (local machine)

1. Open the project in Android Studio.
2. Build the project using Build --> Make Project
3. Run the project using Run --> Run

## Run tests
- Run unit tests: HomeRepositoryTest and HomeViewModelTest
1. Right click on the file and run 

## Run activity tests
- HomeActivityTest
1. Right click on the file and run 

