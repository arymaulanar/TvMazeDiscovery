package com.paopeye.tvmazediscovery.presentation.favorite

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.paopeye.tvmazediscovery.R
import com.paopeye.tvmazediscovery.presentation.base.LocalNetworkState
import com.paopeye.tvmazediscovery.presentation.base.UiState
import com.paopeye.tvmazediscovery.uikit.widget.emptyfavorite.EmptyFavoritesView
import com.paopeye.tvmazediscovery.uikit.widget.errordialog.ErrorDialog
import com.paopeye.tvmazediscovery.uikit.widget.favoritelist.FavoriteListView
import com.paopeye.tvmazediscovery.uikit.widget.favoritelistshimmer.FavoriteListShimmer

@Composable
fun FavoriteScreen(
    viewModel: FavoriteViewModel = hiltViewModel(),
    onNavigateToHome: () -> Unit,
    onNavigateToDetail: (identifier: String) -> Unit,
) {
    val network = LocalNetworkState.current
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier
            .background(Color.White)
            .padding(16.dp)
            .fillMaxSize()
    ) {
        when (val state = uiState.content) {
            is UiState.Loading -> FavoriteListShimmer()
            is UiState.Success -> FavoriteListView(
                state.data,
                onShowClick = { onNavigateToDetail.invoke(it.toString()) },
                onRemoveClick = { viewModel.onEvent(FavoriteUiEvent.OnDeleteFavoriteMovie(it)) },
            )

            is UiState.Empty -> {
                EmptyFavoritesView(
                    onExploreClick = onNavigateToHome,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp)
                )
            }

            is UiState.Error -> {
                var message = state.message
                if (state.messageRes !== null) message = stringResource(state.messageRes)
                if (uiState.isShowErrorDialog && network.canShowPageDialogs) {
                    ErrorDialog(
                        title = stringResource(R.string.error_title),
                        message = message,
                        onDismiss = {
                            viewModel.onEvent(FavoriteUiEvent.OnShowErrorDialog(false))
                        },
                        confirmText = stringResource(R.string.retry),
                        onConfirm = {
                            viewModel.onEvent(FavoriteUiEvent.OnRetry)
                        },
                        dismissText = stringResource(R.string.close)
                    )
                }
            }
        }
    }
}
