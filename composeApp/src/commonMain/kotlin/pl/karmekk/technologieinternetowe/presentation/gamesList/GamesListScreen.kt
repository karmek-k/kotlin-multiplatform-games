package pl.karmekk.technologieinternetowe.presentation.gamesList

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import pl.karmekk.technologieinternetowe.domain.model.Game

@Composable
fun GamesListScreen(
    modifier: Modifier,
    viewModel: GamesListViewModel,
    onGameClick: (Game) -> Unit
) {
    val gamesState = viewModel.games.collectAsState()
    val games = gamesState.value

    LazyVerticalGrid(
        modifier = Modifier.fillMaxWidth(),
        columns = GridCells.Adaptive(minSize = 200.dp),
        contentPadding = PaddingValues(16.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        items(games) { game ->
            GameItem(
                game = game,
                onGameClick = onGameClick,
            )
        }
    }
}
