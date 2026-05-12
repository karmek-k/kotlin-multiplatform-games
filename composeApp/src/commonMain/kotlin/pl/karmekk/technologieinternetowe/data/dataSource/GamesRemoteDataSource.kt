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

object GamesRemoteDataSource {
//    val games: List<Game> = listOf(
//        Game(
//            id = "th01",
//            titleEnglish = "Highly Responsive to Prayers",
//            titleJapanese = "東方靈異伝",
//            platform = Platform.PC98,
//            coverRes = Res.drawable.th01cover
//        ),
//        Game(
//            id = "th06",
//            titleEnglish = "Embodiment of Scarlet Devil",
//            titleJapanese = "東方紅魔郷",
//            platform = Platform.WINDOWS,
//            coverRes = Res.drawable.th06cover
//        ),
//        Game(
//            id = "th07",
//            titleEnglish = "Perfect Cherry Blossom",
//            titleJapanese = "東方妖々夢",
//            platform = Platform.WINDOWS,
//            coverRes = Res.drawable.th07cover
//        ),
//        Game(
//            id = "kioh",
//            titleEnglish = "Kioh Gyoku",
//            titleJapanese = "稀翁玉",
//            platform = Platform.WINDOWS,
//            coverRes = Res.drawable.kioh_gyoku
//        )
//    )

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

    @Serializable
    private data class FavoriteResponse(val isFavorite: Boolean)
}