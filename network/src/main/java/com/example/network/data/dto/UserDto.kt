package com.example.network.data.dto

import kotlinx.serialization.Serializable

@Serializable
data class UserDto(
    val id: Int = 0,
    val full_name: String = "",
    val user_name: String = "",
    val phone: String = "",
    val email: String = "",
    val user_id: String = ""
)