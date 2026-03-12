package com.example.mydosug.data.model

import kotlinx.serialization.Serializable

@Serializable
data class TokenModel(
    val refresh: String,
    val access: String
)
