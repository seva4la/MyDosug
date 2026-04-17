package com.example.mydosug.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class UserModel(
    val id: Int?,
    val username: String?,
    @SerialName("first_name")
    val firstName: String?,
    @SerialName("last_name")
    val lastName: String?,
    @SerialName("birth_date")
    val birthDate: String?,
    val age: String?,
    val gender: String?,
    val bio: String?,
    val city:String?,
    val avatar: String?,
    @SerialName("favorite_leisure")
    val favoriteLeisure: List<FavoriteLeisure>?,
    @SerialName("is_profile_completed")
    val isProfileCompleted: Boolean?
)



@Serializable
data class UserCheckAutorization(
    val id: Int,
    val  username: String
)

@Serializable
data class UserResponseModel(
    val username: String
)