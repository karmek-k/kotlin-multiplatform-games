package pl.karmekk.technologieinternetowe.domain.model

import org.jetbrains.compose.resources.DrawableResource

data class Game(
    val id: String,
    val titleJapanese: String,
    val titleEnglish: String,
    val platform: Platform,
    val coverRes: DrawableResource,
)