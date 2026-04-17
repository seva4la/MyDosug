package com.example.mydosug.domain.entity

import com.example.mydosug.data.model.FavoriteLeisure
import kotlinx.serialization.SerialName

data class UserModelUI(
    val id: Int? = 1,
    val username: String? = "",
    val firstName: String? = "",
    val lastName: String? = "",
    val birthDate: String? = "",
    val age: String? = "",
    val gender: String? = "",
    val favoriteLeisure: List<FavoriteLeisureUI>? = listOf(FavoriteLeisureUI()),
    val bio: String? = "",
    val city:String? = "",
    val avatar: String? = "",
    val isProfileCompleted: Boolean? = false
)

