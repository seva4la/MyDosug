package com.example.mydosug.domain.useCase.authenticationUseCases;

import com.example.mydosug.domain.repository.auth.AuthenticationApiRepository;

class GetUserByTokenUseCase(private val authApiRepository: AuthenticationApiRepository) {
    suspend operator fun invoke(token: String): String =
        authApiRepository.getUserByToken(token)

}
