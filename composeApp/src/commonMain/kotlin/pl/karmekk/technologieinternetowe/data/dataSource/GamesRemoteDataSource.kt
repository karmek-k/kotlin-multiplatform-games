package pl.karmekk.technologieinternetowe.data.dataSource

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.engine.cio.CIO
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.statement.HttpResponse
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.Serializable
import pl.karmekk.technologieinternetowe.domain.model.Game

@Serializable
data class FavoriteResponse(val isFavorite: Boolean)

object GamesRemoteDataSource {
    private val client: HttpClient = HttpClient(CIO) {
        install(ContentNegotiation) {
            json()
        }
    }
    private const val ENDPOINT_URL = "http://localhost:8080"

    suspend fun getAllGames(): List<Game> {
        val response: HttpResponse = client.get("$ENDPOINT_URL/games")
        return response.body<List<Game>>()
    }

    suspend fun getGameById(id: String): Game {
        val response: HttpResponse = client.get("$ENDPOINT_URL/games/$id")
        return response.body<Game>()
    }

    suspend fun toggleFavorite(id: String): Boolean? {
        val response: HttpResponse = client.post("$ENDPOINT_URL/games/$id/favorite")
        return response.body<FavoriteResponse>().isFavorite
    }
}