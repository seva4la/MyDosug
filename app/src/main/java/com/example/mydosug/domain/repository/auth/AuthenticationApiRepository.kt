package com.example.mydosug.domain.repository.auth

import com.example.mydosug.domain.entity.TokenResponseUI

interface AuthenticationApiRepository {
    suspend fun getUserByToken(token: String): String

    suspend fun authUser(login: String, password: String): TokenResponseUI
}