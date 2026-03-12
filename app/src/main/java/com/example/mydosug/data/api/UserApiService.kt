package com.example.mydosug.data.api

import com.example.mydosug.data.model.TokenModel
import com.example.mydosug.data.model.TokenRequestModel
import com.example.mydosug.data.model.UserCreateModel
import com.example.mydosug.data.model.UserModel
import com.example.mydosug.data.model.UserResponseModel
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface UserApiService {
    @GET("profile/")
    suspend fun getUser(): UserModel

    @POST("login/")
    suspend fun getToken(
        @Body tokenRequest: TokenRequestModel
    ): TokenModel

    @POST("register/")
    suspend fun createUser(
        @Body userCreate: UserCreateModel
    ): UserResponseModel
}