package com.paopeye.tvmazediscovery.presentation.detail

import com.paopeye.tvmazediscovery.domain.model.Movie

sealed interface MovieDetailUiEvent {
    data class OnToggleFavorite(val movie: Movie) : MovieDetailUiEvent
    data class OnShowErrorDialog(val isShow: Boolean) : MovieDetailUiEvent
    data object OnRetry : MovieDetailUiEvent
}