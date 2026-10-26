package com.example.network.domain.usecase

import com.example.network.domain.ApiResult
import com.example.network.domain.repository.AuthRepository

class LogoutUseCase(private val authRepository: AuthRepository) {
    suspend operator fun invoke(): ApiResult<Unit> {
        return authRepository.logout()
    }
}