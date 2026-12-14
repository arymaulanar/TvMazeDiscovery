package com.paopeye.tvmazediscovery.data.datastate

import com.paopeye.tvmazediscovery.kit.constant.AppError

object ErrorMapper {

    fun map(
        code: Int,
        response: ErrorResponse?
    ): AppError {
        return when (code) {
            404 -> AppError.NotFound
            429 -> AppError.RateLimit
            in 500..599 -> AppError.Server
            else -> AppError.Unknown(
                response?.message
                    ?.takeIf { it.isNotBlank() }
                    ?: "Something went wrong"
            )
        }
    }
}