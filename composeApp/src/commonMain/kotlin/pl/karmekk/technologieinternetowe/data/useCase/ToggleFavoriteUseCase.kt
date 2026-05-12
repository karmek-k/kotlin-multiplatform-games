package pl.karmekk.technologieinternetowe.data.useCase

import pl.karmekk.technologieinternetowe.domain.repository.GamesRepository

class ToggleFavoriteUseCase(private val repository: GamesRepository) {
    suspend operator fun invoke(id: String): Boolean? = repository.toggleFavorite(id)
}
