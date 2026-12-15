package com.paopeye.tvmazediscovery.presentation.favorite

import com.paopeye.tvmazediscovery.domain.model.Movie


sealed interface FavoriteUiEvent {
    data class OnDeleteFavoriteMovie(val movie: Movie) : FavoriteUiEvent
    data class OnShowErrorDialog(val isShow: Boolean) : FavoriteUiEvent
    data object OnRetry : FavoriteUiEvent
}
