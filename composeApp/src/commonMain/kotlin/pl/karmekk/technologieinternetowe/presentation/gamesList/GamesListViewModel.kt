package pl.karmekk.technologieinternetowe.presentation.gamesList

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import pl.karmekk.technologieinternetowe.data.repository.GamesLocalRepository
import pl.karmekk.technologieinternetowe.data.useCase.GetAllGamesUseCase
import pl.karmekk.technologieinternetowe.domain.model.Game

class GamesListViewModel : ViewModel() {
    private val getAllGamesUseCase = GetAllGamesUseCase(
        repository = GamesLocalRepository()
    )

    private val _games = MutableStateFlow<List<Game>>(emptyList())

    val games: StateFlow<List<Game>> = _games

    init {
        fetchAllGames()
    }

    private fun fetchAllGames() {
        viewModelScope.launch {
            _games.value = getAllGamesUseCase()
        }
    }
}