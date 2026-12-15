package com.paopeye.tvmazediscovery.presentation.favorite

import com.paopeye.tvmazediscovery.domain.model.Movie
import com.paopeye.tvmazediscovery.presentation.base.UiState

data class FavoriteUiState(
    val content: UiState<List<Movie>> = UiState.Loading,
    val isShowErrorDialog: Boolean = false
)
