package com.paopeye.tvmazediscovery.kit.constant

import com.paopeye.tvmazediscovery.R


sealed interface AppError {
    data object Network : AppError
    data object Timeout : AppError
    data object Unauthorized : AppError
    data object Forbidden : AppError
    data object NotFound : AppError
    data object RateLimit : AppError
    data object Maintenance : AppError
    data object Server : AppError
    data class Validation(
        val message: String
    ) : AppError

    data class Database(
        val message: String
    ) : AppError

    data class Unknown(
        val message: String
    ) : AppError
}

fun AppError.messageRes(): Int? = when (this) {
    AppError.Network -> R.string.error_network
    AppError.Timeout -> R.string.error_time_out
    AppError.Unauthorized -> R.string.error_unauthorized
    AppError.Forbidden -> R.string.error_forbidden
    AppError.NotFound -> R.string.error_not_found
    AppError.RateLimit -> R.string.error_rate_limit
    AppError.Maintenance -> R.string.error_maintenance
    AppError.Server -> R.string.error_server
    is AppError.Validation -> null
    is AppError.Unknown -> null
    is AppError.Database -> null
}

fun getCustomMessage(appError: AppError): String {
    return when (appError) {
        is AppError.Validation -> appError.message
        is AppError.Unknown -> appError.message
        is AppError.Database -> appError.message
        else -> "Something went wrong."
    }
}
