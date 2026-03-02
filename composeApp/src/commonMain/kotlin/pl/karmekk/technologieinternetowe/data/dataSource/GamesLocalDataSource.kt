package pl.karmekk.technologieinternetowe.data.dataSource

import pl.karmekk.technologieinternetowe.domain.model.Game
import pl.karmekk.technologieinternetowe.domain.model.Platform
import technologieinternetowe.composeapp.generated.resources.Res
import technologieinternetowe.composeapp.generated.resources.gatekeep
import technologieinternetowe.composeapp.generated.resources.graph
import technologieinternetowe.composeapp.generated.resources.koishi_fumo

object GamesLocalDataSource {
    val games: List<Game> = listOf(
        Game(
            id = "koishi",
            title = "Koishi Fumo",
            platforms = listOf(Platform.PC),
            imageRes = Res.drawable.koishi_fumo,
        ),
        Game(
            id = "gatekeep",
            title = "Gatekeep",
            platforms = listOf(Platform.PC, Platform.ANBERNIC),
            imageRes = Res.drawable.gatekeep,
        ),
        Game(
            id = "graph",
            title = "Probability Graph",
            platforms = listOf(Platform.PC),
            imageRes = Res.drawable.graph,
        ),
    )

    fun getGameById(id: String): Game? = games.find { it.id == id }
}