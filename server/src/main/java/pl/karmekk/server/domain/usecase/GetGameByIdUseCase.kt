package pl.karmekk.server.domain.usecase

import pl.karmekk.server.domain.model.Game
import pl.karmekk.server.domain.repository.GameRepository

class GetGameByIdUseCase(private val repository: GameRepository) {
    operator fun invoke(id: Int): Game? = repository.findById(id)
}
