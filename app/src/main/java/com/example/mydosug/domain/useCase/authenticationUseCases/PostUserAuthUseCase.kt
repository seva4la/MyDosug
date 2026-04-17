package com.example.mydosug.domain.useCase.authenticationUseCases

import com.example.mydosug.domain.entity.TokenResponseUI
import com.example.mydosug.domain.repository.auth.AuthenticationApiRepository

class PostUserAuthUseCase(private val authApiRepository: AuthenticationApiRepository) {

    suspend operator fun invoke(login: String, password: String): TokenResponseUI =
        authApiRepository.authUser(login, password)
}