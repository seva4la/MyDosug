package com.example.mydosug.data.api

import com.example.mydosug.data.model.TokenResponseModel
import com.example.mydosug.data.model.TokenRequestModel
import com.example.mydosug.data.model.UserCheckAutorization
import com.example.mydosug.data.model.UserCreateModel
import com.example.mydosug.data.model.UserModel
import com.example.mydosug.data.model.UserPatchResponse
import com.example.mydosug.data.model.UserResponseModel
import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Multipart
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.Part
import retrofit2.http.PartMap

interface UserApiService {
    @GET("profile/")
    suspend fun getUser(
        @Header("Authorization") token: String
    ): UserModel

    @POST("login/")
    suspend fun getToken(
        @Body tokenRequest: TokenRequestModel
    ): TokenResponseModel

    @POST("register/")
    suspend fun createUser(
        @Body userCreate: UserCreateModel
    ): UserResponseModel

    @POST("auth/")
    suspend fun authUser(
        @Body tokenRequest: TokenRequestModel
    ): TokenResponseModel


    @GET("auth/check/")
    suspend fun getUserByToken(
        @Header("Authorization") token: String
    ): UserCheckAutorization


    @Multipart
    @PATCH("profile/")
    suspend fun patchUser(
        @Header("Authorization") token: String,
        @Part params: List<MultipartBody.Part>
    ): UserPatchResponse


}