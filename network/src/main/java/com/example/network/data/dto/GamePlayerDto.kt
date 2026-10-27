package com.example.network.data.dto

import kotlinx.serialization.Serializable

@Serializable
data class GamePlayerDto(
    val game_id: Int,
    val user_id: String
)