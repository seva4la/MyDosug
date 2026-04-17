package com.example.mydosug.domain.useCase.authenticationUseCases

import com.example.mydosug.domain.repository.auth.AuthenticationRepository

class GetTokenUseCase(private val authenticationRepository: AuthenticationRepository) {

    suspend operator fun invoke(): String =
        authenticationRepository.getToken()
}