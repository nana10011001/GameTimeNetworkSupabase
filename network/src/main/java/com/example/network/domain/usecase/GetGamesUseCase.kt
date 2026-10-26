package com.example.network.domain.usecase

import com.example.network.domain.ApiResult
import com.example.network.domain.model.Game
import com.example.network.domain.repository.GameRepository

class GetGamesUseCase(private val gameRepository: GameRepository) {
    suspend operator fun invoke(): ApiResult<List<Game>> {
        return gameRepository.getGames()
    }
}