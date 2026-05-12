package pl.karmekk.technologieinternetowe.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class Game(
    val id: String,
    val titleJapanese: String,
    val titleEnglish: String,
    val platform: Platform,
    val coverUrl: String,
    val description: String? = null,
    val isFavorite: Boolean = false,
)