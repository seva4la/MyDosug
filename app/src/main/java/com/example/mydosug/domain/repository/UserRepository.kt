package com.example.mydosug.domain.repository

import com.example.mydosug.data.model.TokenModel
import com.example.mydosug.data.model.UserResponseModel
import com.example.mydosug.domain.entity.UserUI

interface UserRepository {
    suspend fun getUser(): UserUI
    suspend fun getToken(username: String, password: String): TokenModel

    suspend fun createUser(username: String, password: String): UserResponseModel
}