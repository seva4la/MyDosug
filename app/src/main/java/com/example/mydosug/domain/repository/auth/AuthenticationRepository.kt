package com.example.mydosug.domain.repository.auth

interface AuthenticationRepository {

    suspend fun getToken(): String

    suspend fun saveToken(token: String)

}