package com.paopeye.tvmazediscovery.presentation.detail

import com.paopeye.tvmazediscovery.domain.model.Movie
import com.paopeye.tvmazediscovery.kit.extension.emptyString
import com.paopeye.tvmazediscovery.presentation.base.UiState

data class MovieDetailUiState(
    val movieIdentifier: String = emptyString(),
    val movie: UiState<Movie> = UiState.Loading,
    val isShowErrorDialog: Boolean = false,
    val isMovieFavorite: Boolean = false
)