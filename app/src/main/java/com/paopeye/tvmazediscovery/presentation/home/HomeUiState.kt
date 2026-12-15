package com.paopeye.tvmazediscovery.presentation.home

import com.paopeye.tvmazediscovery.domain.model.Movie
import com.paopeye.tvmazediscovery.kit.extension.emptyString
import com.paopeye.tvmazediscovery.presentation.base.UiState

data class HomeUiState(
    val content: UiState<List<Movie>> = UiState.Loading,
    val movies: List<Movie> = emptyList(),
    val query: String = emptyString(),
    val isShowErrorDialog: Boolean = false
)