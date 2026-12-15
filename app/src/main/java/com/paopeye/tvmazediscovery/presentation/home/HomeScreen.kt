package com.paopeye.tvmazediscovery.presentation.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.paopeye.tvmazediscovery.R
import com.paopeye.tvmazediscovery.presentation.base.LocalNetworkState
import com.paopeye.tvmazediscovery.presentation.base.UiState
import com.paopeye.tvmazediscovery.uikit.widget.errordialog.ErrorDialog
import com.paopeye.tvmazediscovery.uikit.widget.movielistitem.MovieList
import com.paopeye.tvmazediscovery.uikit.widget.movielistshimmer.MovieListShimmer
import com.paopeye.tvmazediscovery.uikit.widget.searchbarview.SearchBarView

@Composable
fun HomeScreen(
    viewModel: HomeViewModel = hiltViewModel(),
    onNavigateToDetail: (id: String) -> Unit
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val network = LocalNetworkState.current
    Column(
        modifier = Modifier
            .background(Color.White)
            .padding(16.dp)
            .fillMaxSize(),
    ) {
        if (uiState.content is UiState.Empty) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Image(
                    painter = painterResource(id = R.drawable.ic_empty_search),
                    contentDescription = "empty",
                )
            }
            Spacer(Modifier.height(16.dp))
            Text(
                text = stringResource(R.string.search_not_found),
                style = MaterialTheme.typography.titleMedium
            )
            Spacer(Modifier.height(16.dp))
        }
        SearchBarView(
            query = uiState.query,
            onQueryChange = { viewModel.onEvent(HomeUiEvent.OnChangeQuery(it)) }
        )
        Spacer(Modifier.height(16.dp))

        when (val state = uiState.content) {
            is UiState.Loading -> MovieListShimmer()
            is UiState.Success -> MovieList(state.data, onClickItem = onNavigateToDetail)
            is UiState.Empty -> {
                var emptyMessage = stringResource(R.string.error_empty_movies)
                if (!uiState.query.isBlank()) emptyMessage =
                    stringResource(R.string.error_empty_search)
                Text(
                    emptyMessage,
                    style = MaterialTheme.typography.titleSmall,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center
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
                            viewModel.onEvent(HomeUiEvent.OnShowErrorDialog(false))
                        },
                        confirmText = stringResource(R.string.retry),
                        onConfirm = {
                            viewModel.onEvent(HomeUiEvent.OnRetry)
                        },
                        dismissText = stringResource(R.string.close)
                    )
                }
            }
        }
    }
}