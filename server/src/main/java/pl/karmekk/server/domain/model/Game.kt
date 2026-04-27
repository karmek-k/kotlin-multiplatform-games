package pl.karmekk.server.domain.model

data class Game(
    val id: Int,
    val titleEnglish: String,
    val titleJapanese: String,
    val platform: String,
    val coverUrl: String,
    val description: String,
    val isFavorite: Boolean,
)
