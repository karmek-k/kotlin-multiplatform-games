package pl.karmekk.technologieinternetowe.presentation.gamesList

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import pl.karmekk.technologieinternetowe.data.repository.GamesRemoteRepository
import pl.karmekk.technologieinternetowe.data.useCase.GetAllGamesUseCase
import pl.karmekk.technologieinternetowe.domain.model.Game

class GamesListViewModel : ViewModel() {
    private val repository = GamesRemoteRepository()
    private val getAllGamesUseCase = GetAllGamesUseCase(repository)

    private val _games = MutableStateFlow<List<Game>>(emptyList())
    val games: StateFlow<List<Game>> = _games

    private val _selectedGameDetail = MutableStateFlow<Game?>(null)
    val selectedGameDetail: StateFlow<Game?> = _selectedGameDetail

    init {
        fetchAllGames()
    }

    private fun fetchAllGames() {
        viewModelScope.launch {
            _games.value = getAllGamesUseCase()
        }
    }

    fun selectGame(id: String) {
        viewModelScope.launch {
            _selectedGameDetail.value = repository.getGameDetails(id)
        }
    }

    fun clearSelectedGame() {
        _selectedGameDetail.value = null
    }
}