package com.paopeye.tvmazediscovery.domain.resultstate

import com.paopeye.tvmazediscovery.kit.constant.AppError

sealed interface ResultState<out T> {
    data class Success<T>(
        val data: T
    ) : ResultState<T>

    data class Error(
        val errorMessage: AppError
    ) : ResultState<Nothing>
}
