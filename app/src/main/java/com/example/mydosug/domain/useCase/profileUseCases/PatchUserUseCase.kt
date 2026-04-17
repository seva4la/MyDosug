package com.example.mydosug.domain.useCase.profileUseCases

import com.example.mydosug.domain.entity.UserModelUI
import com.example.mydosug.domain.repository.profile.ProfileRepository
import okhttp3.MultipartBody

class PatchUserUseCase(val profileRepository: ProfileRepository) {

    suspend operator fun invoke(token: String, params: List<MultipartBody.Part>): UserModelUI{
        return profileRepository.patchUser(token, params)
    }

}