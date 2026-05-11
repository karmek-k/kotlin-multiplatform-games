package pl.karmekk.server

import io.ktor.serialization.kotlinx.json.json
import io.ktor.server.application.install
import io.ktor.server.engine.embeddedServer
import io.ktor.server.http.content.staticFiles
import io.ktor.server.netty.Netty
import io.ktor.server.plugins.contentnegotiation.ContentNegotiation
import io.ktor.server.routing.routing
import pl.karmekk.server.application.routes.gameRoutes
import pl.karmekk.server.domain.usecase.GetAllGamesUseCase
import pl.karmekk.server.domain.usecase.GetGameByIdUseCase
import pl.karmekk.server.domain.usecase.ToggleFavoriteUseCase
import pl.karmekk.server.infrastructure.database.DatabaseFactory
import pl.karmekk.server.infrastructure.repository.GameRepositoryImpl
import java.io.File

fun main() {
    DatabaseFactory.init()

    val repository = GameRepositoryImpl()
    val getAllGames = GetAllGamesUseCase(repository)
    val getGameById = GetGameByIdUseCase(repository)
    val toggleFavorite = ToggleFavoriteUseCase(repository)

    embeddedServer(Netty, port = 8080) {
        install(ContentNegotiation) {
            json()
        }
        routing {
            staticFiles("/covers", File("data/covers"))
            gameRoutes(getAllGames, getGameById, toggleFavorite)
        }
    }.start(wait = true)
}
