package pl.karmekk.server.domain.usecase

import pl.karmekk.server.domain.model.Game
import pl.karmekk.server.domain.repository.GameRepository

class GetAllGamesUseCase(private val repository: GameRepository) {
    operator fun invoke(): List<Game> = repository.findAll()
}
