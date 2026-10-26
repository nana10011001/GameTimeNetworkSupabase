package com.example.network.domain.usecase

import com.example.network.domain.ApiResult
import com.example.network.domain.model.Statistics
import com.example.network.domain.repository.StatisticsRepository

class GetUserStatisticsUseCase(private val statisticsRepository: StatisticsRepository) {
    suspend operator fun invoke(id: String): ApiResult<List<Statistics>> {
        return statisticsRepository.getUserStatistics(id)
    }
}