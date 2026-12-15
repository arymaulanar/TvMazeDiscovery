package com.paopeye.tvmazediscovery.data

import android.database.sqlite.SQLiteException
import com.paopeye.tvmazediscovery.domain.resultstate.ResultState
import com.paopeye.tvmazediscovery.kit.constant.AppError
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlin.coroutines.cancellation.CancellationException

fun <T> safeDbFlow(
    action: () -> Flow<T>
): Flow<ResultState<T>> {
    return flow {
        emitAll(
            action().map<T, ResultState<T>> {
                ResultState.Success(it)
            }
        )
    }.catch { e ->
        if (e is CancellationException) throw e

        emit(
            ResultState.Error(
                when (e) {
                    is SQLiteException -> AppError.Database(
                        e.message ?: "Database operation failed"
                    )

                    else -> AppError.Unknown(
                        e.message ?: "Unknown database error"
                    )
                }
            )
        )
    }
}