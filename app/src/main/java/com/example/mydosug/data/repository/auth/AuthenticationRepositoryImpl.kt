package com.example.mydosug.data.repository.auth

import com.example.mydosug.data.local.sharedPref.AuthenticationSharedPrefDataSource
import com.example.mydosug.domain.repository.auth.AuthenticationRepository

class AuthenticationRepositoryImpl(
    private val localDataSource: AuthenticationSharedPrefDataSource,
) : AuthenticationRepository {

    override suspend fun getToken(): String {
        return localDataSource.getToken()
    }

    override suspend fun saveToken(token: String) {
        localDataSource.saveToken(token)
    }

}