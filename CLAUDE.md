# CLAUDE.md

## Project Overview

Touhou game catalog — a university project for the "Technologie Internetowe" (Internet Technologies) course. Displays Touhou series game information across Android, Desktop, and Web with a supporting Ktor backend.

**Package:** `pl.karmekk.technologieinternetowe` (app) / `pl.karmekk.server` (server)

## Tech Stack

| Layer | Technology |
|---|---|
| Language | Kotlin 2.3.0 |
| UI | Compose Multiplatform 1.10.0 |
| HTTP Server | Ktor 3.4.1 (Netty engine) |
| HTTP Client | Ktor 3.4.2 (CIO engine) |
| Database | Exposed 1.2.0 + H2 2.4.240 (in-memory) |
| Async | kotlinx-coroutines 1.10.2 |
| Build | Gradle 8.x with Kotlin DSL + version catalog |

**Platforms:** Android (minSdk 24), Desktop/JVM, Web (JS + WebAssembly)

## Modules

- **`composeApp/`** — Kotlin Multiplatform Compose app (Android + Desktop + Web)
- **`server/`** — Ktor backend server (JVM only)

## Architecture

Clean architecture with three layers inside `composeApp/src/commonMain/`:

```
domain/
  model/          # Game, Platform data classes
  repository/     # GamesRepository interface
data/
  dataSource/     # GamesLocalDataSource, GamesRemoteDataSource (TODO: integrate)
  repository/     # GamesRepositoryImpl
  useCase/        # GetAllGamesUseCase
presentation/
  gamesList/      # GamesListScreen, GamesListViewModel, GameItem composables
  theme/          # Colors, dimensions
```

MVVM: ViewModels expose `StateFlow` with `WhileSubscribed(5000)`, screens collect with `collectAsState()`.

## Server API

Base URL: `http://localhost:8080`

| Method | Path | Description |
|---|---|---|
| GET | `/` | Returns `幻想郷へようこそ` |
| GET | `/hello/{name}` | Returns `{"message": "Hello, {name}"}` |
| GET | `/games` | Returns games from H2 database as JSON |

Database: H2 in-memory (`jdbc:h2:mem:test;DB_CLOSE_DELAY=-1`). `Games` table fields: `id`, `titleJapanese`, `titleEnglish`, `platform`, `coverName`.

## Build & Run

Run on Windows with `.\gradlew.bat`, on Linux/Mac with `./gradlew`.

```bash
# Android
./gradlew :composeApp:assembleDebug

# Desktop
./gradlew :composeApp:run

# Web (Wasm — preferred)
./gradlew :composeApp:wasmJsBrowserDevelopmentRun

# Web (JS — legacy browser support)
./gradlew :composeApp:jsBrowserDevelopmentRun

# Backend server
./gradlew :server:run
```

## Course Progression & Pending Work

The project follows the lecture sequence below. Completed items are already in the codebase; items marked **TODO** are what's next.

### Lecture 1 — KMP fundamentals
- [x] Project scaffolded with Android, Desktop, Web targets
- [x] `commonMain` / platform-specific source sets configured
- [x] `expect`/`actual` for platform detection (`Platform.kt`)

### Lecture 2 — Clean Architecture + MVVM
- [x] Domain layer: `Game` model, `GamesRepository` interface
- [x] Data layer: `GamesLocalDataSource`, `GamesLocalRepository`, `GetAllGamesUseCase`
- [x] Presentation layer: `GamesListViewModel`, `GamesListScreen`, `GameItem`

### Lecture 3 — Compose Multiplatform UI
- [x] `LazyVerticalGrid` with `GridCells.Adaptive` for responsive layout
- [x] `GameItem` composable with cover image and bronze title bar
- [x] Material3 theme + custom `Dimens` and `Bronze` color tokens

### Lecture 4 — Ktor server + JSON
- [x] Ktor server on port 8080 with `ContentNegotiation` (kotlinx JSON)
- [x] `GET /`, `GET /hello/{name}`, `GET /games` endpoints
- [ ] **TODO**: Proper DTO classes for `/games` (currently returns raw `Map`)

### Lecture 5 — Database + frontend-backend integration
- [x] Exposed + H2 in-memory database with `Games` table
- [x] `GamesRemoteDataSource` skeleton with Ktor client
- [ ] **TODO**: Wire `GamesRemoteDataSource` into the repository (currently only local data is used)
- [ ] **TODO**: Guard the DB seed so it doesn't insert duplicates on every startup
- [ ] **TODO**: Move images server-side (static file serving via Ktor) instead of bundling in the app

### Lecture 7 — Backend refactoring (graded for "very good")
The server currently mixes routing, business logic, and DB queries in `Server.kt`. The expected layered structure is:

```
server/src/main/java/pl/karmekk/server/
  domain/
    model/         # Game.kt, Platform.kt
    repository/    # GameRepository.kt (interface)
    usecase/       # GetGamesUseCase.kt, CreateGameUseCase.kt, ...
  infrastructure/
    database/      # GamesTable.kt, DatabaseFactory.kt
    repository/    # GameRepositoryImpl.kt
  application/
    mapper/        # GameMapper.kt
    dto/           # GameUpdateRequest.kt, GameUpdateResponse.kt
    routes/        # GameRoutes.kt
  Server.kt
```

Multi-platform Ktor client integration (also graded for "very good"):
- `HttpClientProvider` in `commonMain` using `expect`/`actual` for the engine
- `androidMain` → OkHttp engine + Android `network-security-config`
- `jvmMain` → OkHttp engine + `Logging` plugin
- `webMain` → JS engine

### Lecture 8 — Dependency injection
- [ ] **TODO**: Add DI to the server (see Ktor DI docs)

## Known TODOs (summary)

- `GamesRemoteDataSource` exists but is not wired into the repository
- Server `/games` returns raw maps — needs proper DTO/serialization classes
- DB seed runs on every startup (no duplicate guard)
- `onGameClick` in `App.kt` is a no-op — game detail screen not implemented
- Images are bundled in the app — should be served as static assets from the server
- Backend needs layered refactor (domain / infrastructure / application)
- Ktor client needs platform-specific engine wiring via `expect`/`actual`
