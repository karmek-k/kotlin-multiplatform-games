package pl.karmekk.technologieinternetowe.data.repository

import pl.karmekk.technologieinternetowe.data.dataSource.GamesRemoteDataSource
import pl.karmekk.technologieinternetowe.domain.model.Game
import pl.karmekk.technologieinternetowe.domain.repository.GamesRepository

class GamesRemoteRepository : GamesRepository {
    override suspend fun getAllGames(): List<Game> = GamesRemoteDataSource.getAllGames()

    override suspend fun getGameDetails(id: String): Game? = GamesRemoteDataSource.getGameById(id)

    override suspend fun toggleFavorite(id: String): Boolean? = GamesRemoteDataSource.toggleFavorite(id)
}