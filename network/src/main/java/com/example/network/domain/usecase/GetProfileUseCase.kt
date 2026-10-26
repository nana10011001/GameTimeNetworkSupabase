package com.example.network.domain.usecase

import com.example.network.domain.ApiResult
import com.example.network.domain.model.User
import com.example.network.domain.repository.ProfileRepository

class GetProfileUseCase(private val profileRepository: ProfileRepository) {
    suspend operator fun invoke(id: String): ApiResult<User> {
        return profileRepository.getProfile(id)
    }
}