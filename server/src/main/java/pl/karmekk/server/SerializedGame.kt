package pl.karmekk.server

import kotlinx.serialization.Serializable

@Serializable
data class SerializedGame(
    val titleJapanese: String,
    val titleEnglish: String,
    val platform: String,
    val coverUrl: String,
    val description: String,
)
