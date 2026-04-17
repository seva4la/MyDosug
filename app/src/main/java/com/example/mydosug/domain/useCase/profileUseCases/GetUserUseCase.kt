package com.example.mydosug.domain.useCase.profileUseCases

import com.example.mydosug.domain.entity.UserModelUI
import com.example.mydosug.domain.repository.profile.ProfileRepository

class GetUserUseCase(val profileRepository: ProfileRepository) {

    suspend operator fun invoke(token: String): UserModelUI{
        return profileRepository.getUser(token)
    }

}