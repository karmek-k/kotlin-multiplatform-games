package pl.karmekk.technologieinternetowe.data.repository

import pl.karmekk.technologieinternetowe.data.dataSource.GamesLocalDataSource
import pl.karmekk.technologieinternetowe.domain.model.Game
import pl.karmekk.technologieinternetowe.domain.repository.GamesRepository

class GamesLocalRepository : GamesRepository {
    override suspend fun getAllGames(): List<Game> = GamesLocalDataSource.games

    override suspend fun getGameDetails(id: String): Game? = GamesLocalDataSource.getGameById(id)
}