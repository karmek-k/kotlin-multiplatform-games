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
| Database | Exposed 1.2.0 + SQLite (xerial 3.49.1.0, file-based) |
| Async | kotlinx-coroutines 1.10.2 |
| Build | Gradle 8.x with Kotlin DSL + version catalog |

**Platforms:** Android (minSdk 24), Desktop/JVM, Web (JS + WebAssembly)

## Modules

- **`composeApp/`** — Kotlin Multiplatform Compose app (Android + Desktop + Web)
- **`server/`** — Ktor backend server (JVM only)

## Architecture

### App (`composeApp/src/commonMain/`)

Clean architecture with three layers:

```
domain/
  model/          # Game (id, titles, platform, coverUrl, description?, isFavorite), Platform
  repository/     # GamesRepository interface (getAllGames, getGameDetails, toggleFavorite)
data/
  dataSource/     # GamesRemoteDataSource — Ktor CIO HTTP client
  repository/     # GamesRemoteRepository
  useCase/        # GetAllGamesUseCase, ToggleFavoriteUseCase
presentation/
  gamesList/      # GamesListScreen, GamesListViewModel, GameItem
  theme/          # Colors, Dimens
```

MVVM: ViewModels expose `StateFlow` with `WhileSubscribed(5000)`, screens collect with `collectAsState()`.

### Server (`server/src/main/java/pl/karmekk/server/`)

```
domain/
  model/          # Game (id, titles, platform, coverUrl, description, isFavorite)
  repository/     # GameRepository interface (findAll, findById, toggleFavorite)
  usecase/        # GetAllGamesUseCase, GetGameByIdUseCase, ToggleFavoriteUseCase
infrastructure/
  database/       # GamesTable, DatabaseFactory (SQLite, seeds from data/games.json)
  repository/     # GameRepositoryImpl
application/
  dto/            # GameListItemDto (includes isFavorite), GameDetailDto
  mapper/         # GameMapper (toListItemDto, toDetailDto)
  routes/         # GameRoutes
Server.kt
```

## Server API

Base URL: `http://localhost:8080`

| Method | Path | Description |
|---|---|---|
| GET | `/` | Returns `幻想郷へようこそ` |
| GET | `/hello/{name}` | Returns `{"message": "Hello, {name}"}` |
| GET | `/games` | Returns all games as `List<GameListItemDto>` |
| GET | `/games/{id}` | Returns single game as `GameDetailDto`, 404 if not found |
| POST | `/games/{id}/favorite` | Toggles favorite, returns `{"isFavorite": bool}` |
| GET | `/covers/{file}` | Serves static cover images from `data/covers/` |

Database: SQLite file `games.db` (created next to the working directory). `GamesTable` fields: `id` (PK autoIncrement), `titleJapanese`, `titleEnglish`, `platform`, `coverUrl`, `description`, `isFavorite`. Seeded from `data/games.json` on first run only (guarded by row count check).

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

# Backend server (run from project root so data/ is resolvable)
./gradlew :server:run
```

## Course Progression & Pending Work

### Lecture 1 — KMP fundamentals
- [x] Project scaffolded with Android, Desktop, Web targets
- [x] `commonMain` / platform-specific source sets configured
- [x] `expect`/`actual` for platform detection (`Platform.kt`)

### Lecture 2 — Clean Architecture + MVVM
- [x] Domain layer: `Game` model, `GamesRepository` interface
- [x] Data layer: `GamesRemoteDataSource`, `GamesRemoteRepository`, `GetAllGamesUseCase`
- [x] Presentation layer: `GamesListViewModel`, `GamesListScreen`, `GameItem`

### Lecture 3 — Compose Multiplatform UI
- [x] `LazyVerticalGrid` with `GridCells.Adaptive` for responsive layout
- [x] `GameItem` composable with cover image and bronze title bar
- [x] Material3 theme + custom `Dimens` and `Bronze` color tokens

### Lecture 4 — Ktor server + JSON
- [x] Ktor server on port 8080 with `ContentNegotiation` (kotlinx JSON)
- [x] `GET /`, `GET /hello/{name}`, `GET /games` endpoints
- [x] Proper DTO classes (`GameListItemDto`, `GameDetailDto`) with mapper

### Lecture 5 — Database + frontend-backend integration
- [x] Exposed + SQLite database with `Games` table
- [x] `GamesRemoteDataSource` wired into `GamesRemoteRepository`
- [x] DB seed guarded against duplicates on restart
- [x] Cover images served as static files from server (`/covers/{file}`)

### Lecture 7 — Backend refactoring (graded for "very good")
- [x] Server refactored into `domain/`, `infrastructure/`, `application/` layers
- [x] Use cases: `GetAllGamesUseCase`, `GetGameByIdUseCase`, `ToggleFavoriteUseCase`
- [ ] **TODO**: Multi-platform Ktor client via `expect`/`actual` (`HttpClientProvider`)
  - `androidMain` → OkHttp engine + Android `network-security-config`
  - `jvmMain` → OkHttp engine + `Logging` plugin
  - `webMain` → JS engine
  - Currently all platforms use CIO engine from `commonMain`

### Lecture 8 — Dependency injection
- [ ] **TODO**: Add DI to the server (see Ktor DI docs)

## Known TODOs (summary)

- Ktor client needs platform-specific engine wiring via `expect`/`actual`
- Server needs dependency injection (Lecture 8)
