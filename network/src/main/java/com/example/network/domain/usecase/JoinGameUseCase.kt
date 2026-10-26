package com.example.network.domain.usecase

import com.example.network.domain.ApiResult
import com.example.network.domain.repository.GameRepository

class JoinGameUseCase(private val gameRepository: GameRepository) {
    suspend operator fun invoke(gameId: Int, userId: String): ApiResult<Unit> {
        return gameRepository.joinGame(gameId, userId)
    }
}