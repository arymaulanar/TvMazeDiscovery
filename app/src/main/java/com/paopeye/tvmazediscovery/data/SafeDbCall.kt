package com.paopeye.tvmazediscovery.data

import android.database.sqlite.SQLiteException
import com.paopeye.tvmazediscovery.domain.resultstate.ResultState
import com.paopeye.tvmazediscovery.kit.constant.AppError
import kotlin.coroutines.cancellation.CancellationException

suspend inline fun <T> safeDbCall(
    crossinline action: suspend () -> T
): ResultState<T> {
    return try {
        ResultState.Success(action())
    } catch (e: CancellationException) {
        throw e
    } catch (e: SQLiteException) {
        ResultState.Error(
            AppError.Database(
                e.message ?: "Database operation failed"
            )
        )
    } catch (e: Exception) {
        ResultState.Error(
            AppError.Unknown(
                e.message ?: "Unknown database error"
            )
        )
    }
}