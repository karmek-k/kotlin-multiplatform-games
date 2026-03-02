package pl.karmekk.technologieinternetowe.data.useCase

import pl.karmekk.technologieinternetowe.domain.model.Game
import pl.karmekk.technologieinternetowe.domain.repository.GamesRepository

class GetAllGamesUseCase(
    private val repository: GamesRepository
) {
    suspend operator fun invoke(): List<Game> = repository.getAllGames()
}