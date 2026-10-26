package com.example.network.domain.usecase

import com.example.network.domain.ApiResult
import com.example.network.domain.model.Statistics
import com.example.network.domain.repository.StatisticsRepository

class SaveGameResultUseCase(private val statisticsRepository: StatisticsRepository) {
    suspend operator fun invoke(statistics: Statistics): ApiResult<Unit> {
        return statisticsRepository.saveGameResult(statistics)
    }
}