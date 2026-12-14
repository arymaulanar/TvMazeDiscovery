package com.paopeye.tvmazediscovery.presentation.base

import com.paopeye.tvmazediscovery.kit.extension.emptyString

sealed interface UiState<out T> {

    data object Loading : UiState<Nothing>

    data class Success<T>(
        val data: T
    ) : UiState<T>

    data class Error(
        val messageRes: Int?,
        val message: String = emptyString()
    ) : UiState<Nothing>

    data object Empty : UiState<Nothing>
}