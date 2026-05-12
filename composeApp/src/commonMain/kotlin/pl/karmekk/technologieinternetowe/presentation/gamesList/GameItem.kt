package pl.karmekk.technologieinternetowe.presentation.gamesList

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import pl.karmekk.technologieinternetowe.domain.model.Game
import pl.karmekk.technologieinternetowe.presentation.theme.Bronze
import pl.karmekk.technologieinternetowe.presentation.theme.Dimens

@Composable
fun GameItem(
    game: Game,
    onGameClick: (Game) -> Unit,
    onFavoriteClick: (Game) -> Unit,
) {
    Column {
        AsyncImage(
            model = game.coverUrl,
            contentDescription = game.titleEnglish,
            modifier = Modifier
                .height(Dimens.GameBoxHeight)
                .width(Dimens.GameBoxWidth)
                .clickable { onGameClick(game) },
        )

        Box(
            modifier = Modifier
                .background(Bronze)
                .width(Dimens.GameBoxWidth)
                .padding(vertical = Dimens.PaddingSmall),
            contentAlignment = Alignment.Center,
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = game.titleJapanese,
                        color = Color.White,
                        style = MaterialTheme.typography.headlineSmall,
                    )
                    Text(
                        text = game.titleEnglish,
                        color = Color.White,
                        style = MaterialTheme.typography.bodyMedium,
                    )
                }
                IconButton(
                    onClick = { onFavoriteClick(game) },
                    modifier = Modifier.size(36.dp),
                ) {
                    Icon(
                        imageVector = if (game.isFavorite) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                        contentDescription = if (game.isFavorite) "Unfavorite" else "Favorite",
                        tint = Color.White,
                    )
                }
                Spacer(modifier = Modifier.width(4.dp))
            }
        }
    }
}
