package com.example.mydosug.data.model

import kotlinx.serialization.Serializable

@Serializable
data class TokenRequestModel(
    val username: String,
    val password: String
)
