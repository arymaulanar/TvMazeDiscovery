package com.paopeye.tvmazediscovery.presentation.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.paopeye.tvmazediscovery.presentation.base.UiState
import com.paopeye.tvmazediscovery.uikit.widget.movielistitem.MovieList
import com.paopeye.tvmazediscovery.uikit.widget.movielistshimmer.MovieListShimmer
import com.paopeye.tvmazediscovery.uikit.widget.searchbarview.SearchBarView

@Composable
fun HomeScreen(
    viewModel: HomeViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    Column(
        modifier = Modifier
            .background(Color.White)
            .padding(16.dp)
            .fillMaxSize()
    ) {
        SearchBarView(
            query = uiState.query,
            onQueryChange = { viewModel.onEvent(HomeUiEvent.OnChangeQuery(it)) }
        )
        Spacer(Modifier.height(16.dp))

        when (val state = uiState.content) {
            is UiState.Loading -> MovieListShimmer()
            is UiState.Success -> MovieList(state.data)
            is UiState.Empty -> {
                var emptyMessage = "movies"
                if (!uiState.query.isBlank()) emptyMessage = "search"
                Text(emptyMessage)
            }

            is UiState.Error -> Text("home error")
        }
    }
}