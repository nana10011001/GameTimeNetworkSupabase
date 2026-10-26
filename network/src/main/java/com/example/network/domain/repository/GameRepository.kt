package com.example.network.domain.repository

import com.example.network.domain.ApiResult
import com.example.network.domain.model.Game

interface GameRepository {

    suspend fun createGame(game: Game): ApiResult<Unit>

    suspend fun getGames(): ApiResult<List<Game>>

    suspend fun getGameInfo(id: Int): ApiResult<Game>

    suspend fun getLastWeekCreatedGames(id: String): ApiResult<List<Game>>

    suspend fun joinGame(gameId: Int, userId: String): ApiResult<Unit>
}