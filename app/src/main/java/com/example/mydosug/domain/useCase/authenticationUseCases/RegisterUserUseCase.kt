package com.example.mydosug.domain.useCase.authenticationUseCases

import com.example.mydosug.domain.repository.auth.RegRepository

class RegisterUserUseCase(val regRepository: RegRepository) {

    suspend operator fun invoke(login: String, password: String) =
        regRepository.createUser(login, password)
}