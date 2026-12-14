package com.paopeye.tvmazediscovery.domain.resultstate

sealed class ResultState<out T>() {
    data class Success<T>(
        val data: T
    ) : ResultState<T>

    data class Error(
        val errorMessage: AppError
    ) : ResultState<Nothing>
}
