package com.example.mydosug.data.model

import kotlinx.serialization.Serializable

@Serializable
data class FavoriteLeisure(
    val id: Int,
    val name: String
)