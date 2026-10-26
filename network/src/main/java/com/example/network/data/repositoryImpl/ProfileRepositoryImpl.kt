package com.example.network.data.repositoryImpl

import android.util.Log
import com.example.network.data.dto.UserDto
import com.example.network.data.mappers.toDto
import com.example.network.data.mappers.toModel
import com.example.network.data.supabase.Connect.supabase
import com.example.network.data.util.executeRequest
import com.example.network.domain.ApiResult
import com.example.network.domain.model.User
import com.example.network.domain.repository.ProfileRepository
import io.github.jan.supabase.postgrest.postgrest

class ProfileRepositoryImpl: ProfileRepository {
    override suspend fun createProfile(user: User): ApiResult<Unit> {
        return executeRequest(
            tag = "ProfileRepository",
            errorMessage = "Не удалось создать профиль."
        ) {
            supabase.postgrest["profile"].insert(user.toDto())

            Log.d("ProfileRepository", "createProfile: success")
            Unit
        }
    }

    override suspend fun editProfile(user: User): ApiResult<Unit> {
        return executeRequest(
            tag = "ProfileRepository",
            errorMessage = "Не удалось обновить профиль."
        ) {
            supabase.postgrest["profile"].update(user.toDto()) {
                filter {
                    eq("user_id", user.userId)
                }
            }

            Log.d("ProfileRepository", "editProfile: success")
            Unit
        }
    }

    override suspend fun getProfile(id: String): ApiResult<User> {
        return executeRequest(
            tag = "ProfileRepository",
            errorMessage = "Не удалось получить профиль."
        ) {
            val profile = supabase.postgrest["profile"]
                .select {
                    filter {
                        eq("user_id", id)
                    }
                }
                .decodeSingle<UserDto>()
                .toModel()

            Log.d("ProfileRepository", "getProfile: success")
            profile
        }
    }
}