package com.paopeye.tvmazediscovery.presentation.home

import com.paopeye.tvmazediscovery.domain.model.Movie

sealed interface HomeUiEvent {
    data class OnClickMovie(val movie: Movie) : HomeUiEvent
    data class OnChangeQuery(val query: String) : HomeUiEvent
}
