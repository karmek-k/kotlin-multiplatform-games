package pl.karmekk.technologieinternetowe.presentation.gamesList

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun GamesListScreen(
    modifier: Modifier,
    viewModel: GamesListViewModel,
) {
    val games = viewModel.games.collectAsState().value
    val selectedGame = viewModel.selectedGameDetail.collectAsState().value

    selectedGame?.let { game ->
        AlertDialog(
            onDismissRequest = { viewModel.clearSelectedGame() },
            title = {
                Column {
                    Text(
                        text = game.titleJapanese,
                        style = MaterialTheme.typography.headlineSmall,
                    )
                    Text(
                        text = game.titleEnglish,
                        style = MaterialTheme.typography.titleMedium,
                    )
                }
            },
            text = {
                val description = game.description
                if (description != null) {
                    Text(
                        text = description,
                        style = MaterialTheme.typography.bodyMedium,
                    )
                } else {
                    CircularProgressIndicator()
                }
            },
            confirmButton = {
                TextButton(onClick = { viewModel.clearSelectedGame() }) {
                    Text("Close")
                }
            },
        )
    }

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
                onGameClick = { viewModel.selectGame(it.id) },
                onFavoriteClick = { viewModel.toggleFavorite(it.id) },
            )
        }
    }
}
