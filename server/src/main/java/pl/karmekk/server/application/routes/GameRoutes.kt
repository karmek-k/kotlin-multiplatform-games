package pl.karmekk.server.application.routes

import io.ktor.http.HttpStatusCode
import io.ktor.server.response.respond
import io.ktor.server.routing.Route
import io.ktor.server.routing.get
import io.ktor.server.routing.post
import pl.karmekk.server.application.mapper.toDetailDto
import pl.karmekk.server.application.mapper.toListItemDto
import pl.karmekk.server.domain.usecase.GetAllGamesUseCase
import pl.karmekk.server.domain.usecase.GetGameByIdUseCase
import pl.karmekk.server.domain.usecase.ToggleFavoriteUseCase

fun Route.gameRoutes(
    getAllGames: GetAllGamesUseCase,
    getGameById: GetGameByIdUseCase,
    toggleFavorite: ToggleFavoriteUseCase,
) {
    get("/games") {
        call.respond(getAllGames().map { it.toListItemDto() })
    }

    get("/games/{id}") {
        val id = call.parameters["id"]?.toIntOrNull() ?: -1
        val game = getGameById(id)

        if (game == null) {
            call.respond(HttpStatusCode.NotFound)
            return@get
        }

        call.respond(game.toDetailDto())
    }

    post("/games/{id}/favorite") {
        val id = call.parameters["id"]?.toIntOrNull()
            ?: return@post call.respond(HttpStatusCode.BadRequest)

        val isFavorite = toggleFavorite(id)
            ?: return@post call.respond(HttpStatusCode.NotFound)

        call.respond(mapOf("isFavorite" to isFavorite))
    }
}
