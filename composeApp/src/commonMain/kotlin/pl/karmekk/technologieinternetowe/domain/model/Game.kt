package pl.karmekk.technologieinternetowe.domain.model

import kotlinx.serialization.Serializable
import org.jetbrains.compose.resources.DrawableResource

@Serializable
data class Game(
    val id: String,
    val titleJapanese: String,
    val titleEnglish: String,
    val platform: Platform,
    val coverRes: DrawableResource,
)