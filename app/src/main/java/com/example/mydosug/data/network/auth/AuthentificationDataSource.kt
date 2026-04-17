package com.example.mydosug.data.network.auth

import com.example.mydosug.data.api.UserApiService
import com.example.mydosug.data.model.UserCheckAutorization

interface AuthentificationDataSource{
    suspend fun getUserByToken(token: String): UserCheckAutorization
}

class AuthentificationDataSourceImpl(private val api: UserApiService): AuthentificationDataSource{

    override suspend fun getUserByToken(token: String): UserCheckAutorization {
        return api.getUserByToken(token)
    }

}