package com.paopeye.tvmazediscovery.presentation.home

sealed interface HomeUiEvent {
    data class OnChangeQuery(val query: String) : HomeUiEvent
    data class OnShowErrorDialog(val isShow: Boolean) : HomeUiEvent
    data object OnRetry : HomeUiEvent
}
