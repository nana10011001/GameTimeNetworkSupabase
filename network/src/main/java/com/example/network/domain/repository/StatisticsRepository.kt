package com.example.network.domain.repository

import com.example.network.domain.ApiResult
import com.example.network.domain.model.Statistics

interface StatisticsRepository {

    suspend fun saveGameResult(statistics: Statistics): ApiResult<Unit>

    suspend fun getUserStatistics(id: String): ApiResult<List<Statistics>>
}