package com.example.mydosug.domain.entity

import kotlinx.serialization.Serializable

@Serializable
data class FavoriteLeisureUI(
    val id: Int = -1,
    val name: String = ""
)