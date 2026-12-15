package com.paopeye.tvmazediscovery.presentation.detail

import com.paopeye.tvmazediscovery.domain.model.Movie
import com.paopeye.tvmazediscovery.presentation.home.HomeUiEvent

sealed interface MovieDetailUiEvent {
    data class OnClickAddFavorite(val movie: Movie) : MovieDetailUiEvent
    data class OnShowErrorDialog(val isShow: Boolean) : MovieDetailUiEvent
    data object OnRetry : MovieDetailUiEvent
}