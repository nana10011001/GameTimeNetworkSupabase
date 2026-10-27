package com.example.network.data.repositoryImpl

import android.util.Log
import com.example.network.data.dto.GameDto
import com.example.network.data.dto.GamePlayerDto
import com.example.network.data.mappers.toDto
import com.example.network.data.mappers.toModel
import com.example.network.data.supabase.Connect.supabase
import com.example.network.data.util.executeRequest
import com.example.network.domain.ApiResult
import com.example.network.domain.model.Game
import com.example.network.domain.repository.GameRepository
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.postgrest
import kotlinx.datetime.Clock
import kotlinx.datetime.Instant
import kotlin.time.Duration.Companion.days

class GameRepositoryImpl: GameRepository {
    override suspend fun createGame(game: Game): ApiResult<Unit> {
        return executeRequest(
            tag = "GameRepository",
            errorMessage = "Не удалось создать игру."
        ) {
            supabase.postgrest["game"].insert(game.toDto())

            Log.d("GameRepository", "createGame: success")
            Unit
        }
    }

    override suspend fun getGames(): ApiResult<List<Game>> {
        return executeRequest(
            tag = "GameRepository",
            errorMessage = "Не удалось загрузить список игр."
        ) {
            val games = supabase.postgrest["game"]
                .select()
                .decodeList<GameDto>()
                .map { it.toModel() }

            Log.d("GameRepository", "getGames: loaded ${games.size} games")

            games
        }
    }

    override suspend fun getGameInfo(id: Int): ApiResult<Game> {
        return executeRequest(
            tag = "GameRepository",
            errorMessage = "Не удалось получить информацию об игре."
        ) {
            val game = supabase.postgrest["game"]
                .select {
                    filter {
                        eq("id", id)
                    }
                }
                .decodeSingle<GameDto>()
                .toModel()

            Log.d("GameRepository", "getGameInfo: success")

            game
        }
    }

    override suspend fun getLastWeekCreatedGames(id: String): ApiResult<List<Game>> {
        return executeRequest(
            tag = "GameRepository",
            errorMessage = "Не удалось загрузить последние игры пользователя."
        ) {
            val oneWeekAgo: Instant =
                Clock.System.now().minus(7.days)

            val games = supabase.postgrest["game"]
                .select {
                    filter {
                        eq("user_id", id)
                        gte("created_at", oneWeekAgo.toString())
                    }
                }
                .decodeList<GameDto>()
                .map { it.toModel() }

            Log.d(
                "GameRepository",
                "getLastWeekCreatedGames: loaded ${games.size} games"
            )

            games
        }
    }

    override suspend fun joinGame(gameId: Int, userId: String): ApiResult<Unit> {
        return executeRequest(
            tag = "GameRepository",
            errorMessage = "Не удалось присоединиться к игре."
        ) {
            val participant = GamePlayerDto(
                game_id = gameId,
                user_id = userId
            )

            supabase
                .from("game_players")
                .insert(participant)

            Log.d(
                "GameRepository",
                "joinGame: success, gameId=$gameId"
            )

            Unit
        }
    }
}