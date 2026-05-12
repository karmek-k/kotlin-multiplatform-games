package pl.karmekk.server.application.dto

import kotlinx.serialization.Serializable

@Serializable
data class GameListItemDto(
    val id: String,
    val titleEnglish: String,
    val titleJapanese: String,
    val platform: String,
    val coverUrl: String,
    val isFavorite: Boolean,
)
