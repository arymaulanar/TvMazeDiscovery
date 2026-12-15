package com.paopeye.tvmazediscovery.uikit.widget.movielistitem

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.paopeye.tvmazediscovery.domain.model.Movie
import com.paopeye.tvmazediscovery.uikit.widget.movieitem.MovieItem


@Composable
fun MovieList(
    movies: List<Movie>,
    modifier: Modifier = Modifier,
    onClickItem: (id: String) -> Unit
) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(movies.size) { index ->
            Column(
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                MovieItem(movies[index], onClick = onClickItem)
            }
        }
        item {
            Spacer(Modifier.height(8.dp))
        }
    }
}