package pl.karmekk.technologieinternetowe.data.dataSource

import pl.karmekk.technologieinternetowe.domain.model.Game
import pl.karmekk.technologieinternetowe.domain.model.Platform
import technologieinternetowe.composeapp.generated.resources.Res
import technologieinternetowe.composeapp.generated.resources.kioh_gyoku
import technologieinternetowe.composeapp.generated.resources.th01cover
import technologieinternetowe.composeapp.generated.resources.th06cover
import technologieinternetowe.composeapp.generated.resources.th07cover

object GamesLocalDataSource {
    val games: List<Game> = listOf(
        Game(
            id = "th01",
            titleEnglish = "Highly Responsive to Prayers",
            titleJapanese = "東方靈異伝",
            platform = Platform.PC98,
            coverRes = Res.drawable.th01cover
        ),
        Game(
            id = "th06",
            titleEnglish = "Embodiment of Scarlet Devil",
            titleJapanese = "東方紅魔郷",
            platform = Platform.WINDOWS,
            coverRes = Res.drawable.th06cover
        ),
        Game(
            id = "th07",
            titleEnglish = "Perfect Cherry Blossom",
            titleJapanese = "東方妖々夢",
            platform = Platform.WINDOWS,
            coverRes = Res.drawable.th07cover
        ),
        Game(
            id = "kioh",
            titleEnglish = "Kioh Gyoku",
            titleJapanese = "稀翁玉",
            platform = Platform.WINDOWS,
            coverRes = Res.drawable.kioh_gyoku
        )
    )

    fun getGameById(id: String): Game? = games.find { it.id == id }
}