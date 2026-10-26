package com.example.network.domain.usecase

import com.example.network.domain.ApiResult
import com.example.network.domain.model.User
import com.example.network.domain.repository.ProfileRepository

class CreateProfileUseCase(private val profileRepository: ProfileRepository) {
    suspend operator fun invoke(user: User): ApiResult<Unit> {
        return profileRepository.createProfile(user)
    }
}