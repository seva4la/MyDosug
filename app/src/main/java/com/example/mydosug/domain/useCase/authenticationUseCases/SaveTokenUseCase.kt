package com.example.mydosug.domain.useCase.authenticationUseCases

import com.example.mydosug.domain.repository.auth.AuthenticationRepository

class SaveTokenUseCase(val authenticationRepository: AuthenticationRepository) {

    suspend operator fun invoke(token: String) =
        authenticationRepository.saveToken(token)
}