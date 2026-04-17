package com.example.mydosug.data.repository.auth

import com.example.mydosug.data.model.TokenRequestModel
import com.example.mydosug.data.model.TokenResponseModel
import com.example.mydosug.data.network.auth.AuthUserDataSource
import com.example.mydosug.data.network.auth.AuthentificationDataSource
import com.example.mydosug.domain.entity.TokenResponseUI
import com.example.mydosug.domain.repository.auth.AuthenticationApiRepository

class AuthenticationApiRepositoryImpl(
    private val authDataSource: AuthentificationDataSource,
    private val  authUserDataSource: AuthUserDataSource
):AuthenticationApiRepository {


    override suspend fun getUserByToken(token: String): String {
        return authDataSource.getUserByToken(token).id.toString()
    }

    override suspend fun authUser(login: String, password: String): TokenResponseUI {

        val tokenResponse: TokenResponseModel = authUserDataSource.authUser(
            TokenRequestModel(
                username = login,
                password = password
            )
        )

        return TokenResponseUI(
            access = tokenResponse.access,
            refresh = tokenResponse.refresh
        )
    }


}