package com.paopeye.tvmazediscovery.data

import com.google.gson.Gson
import com.paopeye.tvmazediscovery.data.datastate.ErrorMapper
import com.paopeye.tvmazediscovery.data.datastate.ErrorResponse
import com.paopeye.tvmazediscovery.domain.resultstate.ResultState
import com.paopeye.tvmazediscovery.kit.constant.AppError
import retrofit2.HttpException
import java.io.IOException
import java.net.SocketTimeoutException
import kotlin.coroutines.cancellation.CancellationException


suspend fun <T> safeApiCall(
    apiCall: suspend () -> T
): ResultState<T> {
    return try {
        ResultState.Success(apiCall())
    } catch (e: CancellationException) {
        throw e

    } catch (e: HttpException) {
        val error = runCatching {
            e.response()
                ?.errorBody()
                ?.string()
                ?.let { json ->
                    Gson().fromJson(
                        json,
                        ErrorResponse::class.java
                    )
                }
        }.getOrNull()

        ResultState.Error(
            ErrorMapper.map(e.code(), error)
        )

    } catch (e: SocketTimeoutException) {
        ResultState.Error(AppError.Timeout)

    } catch (e: IOException) {
        ResultState.Error(AppError.Network)

    } catch (e: Exception) {
        ResultState.Error(
            AppError.Unknown(
                e.message ?: "Unknown error"
            )
        )
    }
}
