package com.example.mydosug.data.repository.auth

import com.example.mydosug.data.network.auth.RegisterUserDataSource
import com.example.mydosug.domain.repository.auth.RegRepository

class RegRepositoryImpl(
    val regDataSource: RegisterUserDataSource
): RegRepository  {

    override suspend fun createUser(login: String, password: String): String {
        return regDataSource.registerUser(login, password)
    }


}