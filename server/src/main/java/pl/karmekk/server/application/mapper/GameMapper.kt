package pl.karmekk.server.application.mapper

import pl.karmekk.server.application.dto.GameDetailDto
import pl.karmekk.server.application.dto.GameListItemDto
import pl.karmekk.server.domain.model.Game

fun Game.toListItemDto() = GameListItemDto(
    id = id.toString(),
    titleEnglish = titleEnglish,
    titleJapanese = titleJapanese,
    platform = platform,
    coverUrl = coverUrl,
    isFavorite = isFavorite,
)

fun Game.toDetailDto() = GameDetailDto(
    id = id.toString(),
    titleEnglish = titleEnglish,
    titleJapanese = titleJapanese,
    platform = platform,
    coverUrl = coverUrl,
    description = description,
)
