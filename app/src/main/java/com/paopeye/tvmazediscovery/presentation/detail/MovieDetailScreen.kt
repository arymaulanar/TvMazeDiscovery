package com.paopeye.tvmazediscovery.presentation.detail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import com.paopeye.tvmazediscovery.R
import com.paopeye.tvmazediscovery.domain.model.Movie
import com.paopeye.tvmazediscovery.presentation.base.LocalNetworkState
import com.paopeye.tvmazediscovery.presentation.base.UiState
import com.paopeye.tvmazediscovery.uikit.animation.rememberShimmerBrush
import com.paopeye.tvmazediscovery.uikit.widget.errordialog.ErrorDialog
import com.paopeye.tvmazediscovery.uikit.widget.htmltext.HtmlText
import com.paopeye.tvmazediscovery.uikit.widget.pill.Pill
import com.paopeye.tvmazediscovery.uikit.widget.screenscaffold.ScreenScaffold
import com.paopeye.tvmazediscovery.uikit.widget.shimmerbox.ShimmerBox

@Composable
fun MovieDetailScreen(
    viewModel: MovieDetailViewModel = hiltViewModel(),
    onClickBackButton: () -> Unit
) {
    val network = LocalNetworkState.current
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    ScreenScaffold(isShowBackButton = true, onBackClick = onClickBackButton) {
        Column(Modifier.padding(start = 16.dp, end = 16.dp)) {
            when (val state = uiState.movie) {
                is UiState.Success -> MovieDetailView(
                    state.data,
                    uiState.isMovieFavorite,
                    {
                        viewModel.onEvent(
                            MovieDetailUiEvent.OnToggleFavorite(state.data)
                        )
                    }
                )

                is UiState.Error -> {
                    var message = state.message
                    if (state.messageRes !== null) message = stringResource(state.messageRes)
                    if (uiState.isShowErrorDialog && network.canShowPageDialogs) {
                        ErrorDialog(
                            title = stringResource(R.string.error_title),
                            message = message,
                            onDismiss = {
                                viewModel.onEvent(MovieDetailUiEvent.OnShowErrorDialog(false))
                            },
                            confirmText = stringResource(R.string.retry),
                            onConfirm = {
                                viewModel.onEvent(MovieDetailUiEvent.OnRetry)
                            },
                            dismissText = stringResource(R.string.close)
                        )
                    }
                }

                UiState.Empty -> Unit
                UiState.Loading -> MovieDetailShimmer()
            }
        }
    }
}

@Composable
fun MovieDetailShimmer() {
    val brush = rememberShimmerBrush()
    Column(
        modifier = Modifier.fillMaxHeight(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        ShimmerBox(
            brush = brush,
            modifier = Modifier
                .fillMaxWidth(0.65f)
                .height(24.dp)
        )
        ShimmerBox(
            brush = brush,
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
        )
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            repeat(4) {
                ShimmerBox(
                    brush = brush,
                    modifier = Modifier
                        .width(64.dp)
                        .height(24.dp)
                )
            }
        }
        ShimmerBox(
            brush = brush,
            modifier = Modifier
                .fillMaxWidth()
                .height(44.dp)
        )
        ShimmerBox(
            brush = brush,
            modifier = Modifier
                .width(100.dp)
                .height(20.dp)
        )

    }
}

@Composable
fun MovieDetailView(movie: Movie, isFavorite: Boolean, onToggleFavorite: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxHeight(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = movie.name, style = MaterialTheme.typography.titleLarge, modifier = Modifier
                .fillMaxWidth()
                .height(24.dp)
        )
        AsyncImage(
            model = movie.imageUrl,
            contentDescription = movie.name,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
        )
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(movie.genres.size) { tag ->
                Pill(text = movie.genres[tag])
            }
            item {
                Pill(text = movie.status)
            }
            item {
                Pill(text = "${movie.runtimeInMinutes} minutes")
            }
        }
        FavoriteToggleButton(
            isFavorite = isFavorite,
            onToggleFavorite = onToggleFavorite,
            isLoading = false
        )
        Text("Synopsis", style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Bold)
        HtmlText(html = movie.summary)
    }
}

@Composable
fun FavoriteToggleButton(
    isFavorite: Boolean,
    onToggleFavorite: () -> Unit,
    modifier: Modifier = Modifier,
    isLoading: Boolean = false
) {
    val containerColor = if (isFavorite) {
        Color(0xFF00695C)
    } else {
        Color(0xFFA5D6CE)
    }

    val contentColor = if (isFavorite) {
        Color.White
    } else {
        Color(0xFF004D40)
    }

    Button(
        onClick = onToggleFavorite,
        enabled = !isLoading,
        modifier = modifier
            .fillMaxWidth()
            .height(48.dp),
        shape = RoundedCornerShape(8.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = containerColor,
            contentColor = contentColor
        )
    ) {
        Icon(
            imageVector = if (isFavorite) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
            contentDescription = null,
            modifier = Modifier.size(18.dp)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = if (isFavorite) "HAPUS DARI FAVORIT" else "TAMBAH KE FAVORIT",
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.SemiBold,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}