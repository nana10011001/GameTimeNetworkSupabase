package com.example.network.data.repositoryImpl

import android.util.Log
import com.example.network.data.supabase.Connect.supabase
import com.example.network.data.util.executeRequest
import com.example.network.domain.ApiResult
import com.example.network.domain.repository.AuthRepository
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.auth.providers.builtin.Email

class AuthRepositoryImpl: AuthRepository {
    override suspend fun signIn(inputEmail: String, inputPassword: String): ApiResult<String> {
        return executeRequest(
            tag = "AuthRepository",
            errorMessage = "Не удалось войти. Проверьте данные и подключение к интернету."
        ) {
            supabase.auth.signInWith(Email) {
                email = inputEmail
                password = inputPassword
            }

            val userId = getUserId()
                ?: throw IllegalStateException(
                    "User ID is missing after sign-in"
                )

            Log.d("AuthRepository", "signIn: success")

            userId
        }
    }

    override suspend fun registration(
        inputEmail: String,
        inputPassword: String
    ): ApiResult<String> {
        return executeRequest(
            tag = "AuthRepository",
            errorMessage = "Не удалось зарегистрироваться. Проверьте данные и подключение к интернету."
        ) {
            supabase.auth.signUpWith(Email) {
                email = inputEmail
                password = inputPassword
            }

            val userId = getUserId()
                ?: throw IllegalStateException(
                    "User ID is missing after registration"
                )

            Log.d("AuthRepository", "registration: success")

            userId
        }
    }

    override suspend fun logout(): ApiResult<Unit> {
        return executeRequest(
            tag = "AuthRepository",
            errorMessage = "Не удалось выйти из аккаунта."
        ) {
            supabase.auth.signOut()

            Log.d("AuthRepository", "logout: success")

            Unit
        }
    }

    private suspend fun getUserId(): String? {
        supabase.auth.awaitInitialization()
        return supabase.auth.currentUserOrNull()?.id
    }
}