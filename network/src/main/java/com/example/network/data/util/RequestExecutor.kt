package com.example.network.data.util

import android.util.Log
import com.example.network.domain.ApiError
import com.example.network.domain.ApiResult
import kotlin.coroutines.cancellation.CancellationException

/**
 * Универсально выполняет операцию и преобразует её результат
 * в ApiResult, обрабатывая ошибки.
 */

suspend fun <T> executeRequest(tag: String, errorMessage: String, request: suspend () -> T): ApiResult<T> {
    return try {
        ApiResult.Success(request())
    } catch (e: CancellationException) {
        throw e
    } catch (e: Exception) {
        Log.e(tag, "Request failed", e)

        ApiResult.Error(
            ApiError(
                message = errorMessage,
                cause = e
            )
        )
    }
}