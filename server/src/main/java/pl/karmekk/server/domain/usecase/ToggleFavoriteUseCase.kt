package pl.karmekk.server.domain.usecase

import pl.karmekk.server.domain.repository.GameRepository

class ToggleFavoriteUseCase(private val repository: GameRepository) {
    operator fun invoke(id: Int): Boolean? = repository.toggleFavorite(id)
}
