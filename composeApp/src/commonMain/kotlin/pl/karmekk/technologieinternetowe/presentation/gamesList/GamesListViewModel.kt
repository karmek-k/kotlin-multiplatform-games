package pl.karmekk.technologieinternetowe.presentation.gamesList

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import pl.karmekk.technologieinternetowe.data.repository.GamesRemoteRepository
import pl.karmekk.technologieinternetowe.data.useCase.GetAllGamesUseCase
import pl.karmekk.technologieinternetowe.data.useCase.ToggleFavoriteUseCase
import pl.karmekk.technologieinternetowe.domain.model.Game

class GamesListViewModel : ViewModel() {
    private val repository = GamesRemoteRepository()
    private val getAllGamesUseCase = GetAllGamesUseCase(repository)
    private val toggleFavoriteUseCase = ToggleFavoriteUseCase(repository)

    private val _games = MutableStateFlow<List<Game>>(emptyList())
    val games: StateFlow<List<Game>> = _games

    private val _selectedGameDetail = MutableStateFlow<Game?>(null)
    val selectedGameDetail: StateFlow<Game?> = _selectedGameDetail

    init {
        fetchAllGames()
    }

    private fun fetchAllGames() {
        viewModelScope.launch {
            try {
                _games.value = getAllGamesUseCase()
            } catch (ex: Exception) {
                println("fetchAllGames error: $ex")
                _games.value = emptyList()
            }
        }
    }

    fun selectGame(id: String) {
        viewModelScope.launch {
            try {
                _selectedGameDetail.value = repository.getGameDetails(id)
            } catch (ex: Exception) {
                _selectedGameDetail.value = null
                // TODO: error message
            }
        }
    }

    fun clearSelectedGame() {
        _selectedGameDetail.value = null
    }

    fun toggleFavorite(id: String) {
        viewModelScope.launch {
            try {
                val newState = toggleFavoriteUseCase(id) ?: return@launch
                _games.value = _games.value.map { game ->
                    if (game.id == id) game.copy(isFavorite = newState) else game
                }
            } catch (ex: Exception) {
                println("toggleFavorite error: $ex")
            }
        }
    }
}