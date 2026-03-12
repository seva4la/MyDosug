package com.example.mydosug.data.repository

import com.example.mydosug.data.model.TokenModel
import com.example.mydosug.data.model.TokenRequestModel
import com.example.mydosug.data.model.UserCreateModel
import com.example.mydosug.data.model.UserModel
import com.example.mydosug.data.model.UserResponseModel
import com.example.mydosug.data.network.RetrofitClient
import com.example.mydosug.domain.entity.UserUI
import com.example.mydosug.domain.repository.UserRepository

class UserRepositoryImpl: UserRepository {


    override suspend fun getUser(): UserUI {
        val response: UserModel = RetrofitClient.userApiService.getUser()

        return UserUI(
            id = response.id,
            username = response.username,
            firstName = response.firstName,
            lastName = response.lastName,
            birthDate = response.birthDate,
            age = response.age,
            gender = response.gender,
            bio = response.bio,
            city = response.city,
            avatar = response.avatar,
            isProfileCompleted = response.isProfileCompleted
        )
    }

    override suspend fun getToken(
        username: String,
        password: String
    ): TokenModel {

        val response: TokenModel = RetrofitClient.userApiService.getToken(TokenRequestModel(username, password))
        return response
    }

    override suspend fun createUser(
        username: String,
        password: String
    ): UserResponseModel{

        val response: UserResponseModel = RetrofitClient.userApiService.createUser(UserCreateModel(username, password))
        return response
    }


}

