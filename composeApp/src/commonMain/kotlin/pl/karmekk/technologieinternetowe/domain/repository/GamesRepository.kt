package pl.karmekk.technologieinternetowe.domain.repository

import pl.karmekk.technologieinternetowe.domain.model.Game

interface GamesRepository {
    suspend fun getAllGames(): List<Game>
    suspend fun getGameDetails(id: String): Game?
    suspend fun toggleFavorite(id: String): Boolean?
}