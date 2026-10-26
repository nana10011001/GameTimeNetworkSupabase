package com.example.network.domain.usecase

import com.example.network.domain.ApiResult
import com.example.network.domain.model.Game
import com.example.network.domain.repository.GameRepository

class GetLastWeekCreatedGamesUseCase(private val gameRepository: GameRepository) {
    suspend operator fun invoke(id: String): ApiResult<List<Game>> {
        return gameRepository.getLastWeekCreatedGames(id)
    }
}