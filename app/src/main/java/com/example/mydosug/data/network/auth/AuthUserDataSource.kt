package com.example.mydosug.data.network.auth

import com.example.mydosug.data.api.UserApiService
import com.example.mydosug.data.model.TokenRequestModel
import com.example.mydosug.data.model.TokenResponseModel

interface AuthUserDataSource{

    suspend fun authUser(tokenRequest: TokenRequestModel): TokenResponseModel

}

class AuthUserDataSourceImpl(private val api: UserApiService): AuthUserDataSource{

    override suspend fun authUser(tokenRequest: TokenRequestModel): TokenResponseModel {
        return api.authUser(tokenRequest)
    }

}