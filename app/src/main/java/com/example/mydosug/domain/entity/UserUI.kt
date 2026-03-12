package com.example.mydosug.domain.entity

import kotlinx.serialization.SerialName

data class UserUI(
    val id: Int,
    val username: String,
    val firstName: String,
    val lastName: String,
    val birthDate: String,
    val age: String,
    val gender: String,
    val bio: String,
    val city:String,
    val avatar: String,
    val isProfileCompleted: Boolean
)
