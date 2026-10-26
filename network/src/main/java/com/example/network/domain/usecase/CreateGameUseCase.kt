package com.example.network.domain.usecase

import com.example.network.domain.ApiResult
import com.example.network.domain.model.Game
import com.example.network.domain.repository.GameRepository

class CreateGameUseCase(private val gameRepository: GameRepository) {
    suspend operator fun invoke(game: Game): ApiResult<Unit> {
        return gameRepository.createGame(game)
    }
}