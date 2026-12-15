package com.paopeye.tvmazediscovery.presentation.base

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.compositionLocalOf

@Immutable
data class NetworkUiState(
    val isOnline: Boolean = true,
    val offlineDialogDismissed: Boolean = false,
) {
    val canShowPageDialogs: Boolean get() = isOnline || offlineDialogDismissed
}
val LocalNetworkState = compositionLocalOf { NetworkUiState() }