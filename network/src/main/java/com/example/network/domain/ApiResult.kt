package com.example.network.domain

/**
 * Универсальный результат операции взаимодействия с сервером.
 *
 * @param T тип данных, возвращаемых при успешном выполнении.
 */

sealed interface ApiResult<out T> {
    data class Success<T>(
        val data: T
    ) : ApiResult<T>

    data class Error(
        val error: ApiError
    ) : ApiResult<Nothing>
}

/**
 * Информация об ошибке при выполнении операции.
 *
 * @param message понятное описание ошибки.
 * @param cause исходное исключение, если оно есть.
 */

data class ApiError(
    val message: String,
    val cause: Throwable? = null
)