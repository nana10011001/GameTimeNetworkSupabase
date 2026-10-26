package com.example.network.domain.usecase

import com.example.network.domain.ApiResult
import com.example.network.domain.repository.AuthRepository

class SignInUseCase(private val authRepository: AuthRepository) {
    suspend operator fun invoke(email: String, password: String): ApiResult<String> {
        return authRepository.signIn(email, password)
    }
}