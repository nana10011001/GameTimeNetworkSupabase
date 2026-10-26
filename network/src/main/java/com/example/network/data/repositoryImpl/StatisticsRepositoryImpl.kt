package com.example.network.data.repositoryImpl

import android.util.Log
import com.example.network.data.dto.StatisticsDto
import com.example.network.data.mappers.toDto
import com.example.network.data.mappers.toModel
import com.example.network.data.supabase.Connect.supabase
import com.example.network.data.util.executeRequest
import com.example.network.domain.ApiResult
import com.example.network.domain.model.Statistics
import com.example.network.domain.repository.StatisticsRepository
import io.github.jan.supabase.postgrest.postgrest

class StatisticsRepositoryImpl: StatisticsRepository {
    override suspend fun saveGameResult(statistics: Statistics): ApiResult<Unit> {
        return executeRequest(
            tag = "StatisticsRepository",
            errorMessage = "Не удалось сохранить результат игры."
        ) {
            supabase.postgrest["statistics"]
                .insert(statistics.toDto())

            Log.d(
                "StatisticsRepository",
                "saveGameResult: success"
            )

            Unit
        }
    }

    override suspend fun getUserStatistics(id: String): ApiResult<List<Statistics>> {
        return executeRequest(
            tag = "StatisticsRepository",
            errorMessage = "Не удалось загрузить статистику пользователя."
        ) {
            val statistics = supabase.postgrest["statistics"]
                .select {
                    filter {
                        eq("user_id", id)
                    }
                }
                .decodeList<StatisticsDto>()
                .map { it.toModel() }

            Log.d(
                "StatisticsRepository",
                "getUserStatistics: loaded ${statistics.size} records"
            )

            statistics
        }
    }
}