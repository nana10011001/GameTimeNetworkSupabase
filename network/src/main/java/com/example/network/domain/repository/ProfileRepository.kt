package com.example.network.domain.repository

import com.example.network.domain.ApiResult
import com.example.network.domain.model.User

interface ProfileRepository {

    suspend fun createProfile(user: User): ApiResult<Unit>

    suspend fun editProfile(user: User): ApiResult<Unit>

    suspend fun getProfile(id: String): ApiResult<User>
}
