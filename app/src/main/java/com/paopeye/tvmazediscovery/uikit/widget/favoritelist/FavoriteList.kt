package com.paopeye.tvmazediscovery.uikit.widget.favoritelist

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.paopeye.tvmazediscovery.domain.model.Movie
import com.paopeye.tvmazediscovery.uikit.widget.favoriteitem.FavoriteShowRowCard


@Composable
fun FavoriteListView(
    favorites: List<Movie>,
    onShowClick: (Int) -> Unit,
    onRemoveClick: (Movie) -> Unit,
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item(key = "favorites_header") {
            Text(
                text = "Favorit Saya (${favorites.size} Film)",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.padding(bottom = 2.dp)
            )
        }

        items(
            items = favorites,
            key = { it.identifier }
        ) { movie ->
            FavoriteShowRowCard(
                movie = movie,
                onClick = { onShowClick(movie.identifier) },
                onRemoveClick = { onRemoveClick(movie) }
            )
        }
    }
}
