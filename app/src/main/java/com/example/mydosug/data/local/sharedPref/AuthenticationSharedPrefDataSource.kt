package com.example.mydosug.data.local.sharedPref

interface AuthenticationSharedPrefDataSource {
    suspend fun getToken(): String

    suspend fun saveToken(token: String)
}