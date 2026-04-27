package pl.karmekk.server.application.dto

import kotlinx.serialization.Serializable

@Serializable
data class GameDetailDto(
    val id: String,
    val titleEnglish: String,
    val titleJapanese: String,
    val platform: String,
    val coverUrl: String,
    val description: String,
)
