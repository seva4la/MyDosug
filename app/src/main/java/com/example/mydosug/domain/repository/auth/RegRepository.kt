package com.example.mydosug.domain.repository.auth

interface RegRepository {

    suspend fun createUser(login: String, password: String): String

}