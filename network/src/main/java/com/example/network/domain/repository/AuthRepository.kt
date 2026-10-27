package com.example.network.domain.repository

import com.example.network.domain.ApiResult

interface AuthRepository {

    suspend fun signIn(inputEmail: String, inputPassword: String): ApiResult<String>

    suspend fun registration(inputEmail: String, inputPassword: String): ApiResult<String>

    suspend fun logout(): ApiResult<Unit>
}