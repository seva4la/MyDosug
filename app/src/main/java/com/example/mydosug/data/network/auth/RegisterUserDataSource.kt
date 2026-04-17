package com.example.mydosug.data.network.auth

import com.example.mydosug.data.api.UserApiService
import com.example.mydosug.data.model.UserCreateModel

interface RegisterUserDataSource{

    suspend fun registerUser(login: String, password: String): String

}

class RegisterUserDataSourceImpl(val apiService: UserApiService): RegisterUserDataSource{

    override suspend fun registerUser(login: String, password: String):String {
        return apiService.createUser(
            UserCreateModel(
                login,
                password
            )
        ).username.toString()
    }

}