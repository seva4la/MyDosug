package com.example.mydosug.presentation.profile

import com.example.mydosug.domain.entity.UserModelUI
import com.example.mydosug.presentation.register.RegisterState

sealed interface ProfileScreenState {

    data class ProfileContent(
        val user: UserModelUI = UserModelUI()
    ): ProfileScreenState
}

sealed interface ProfileState{

    data object Initial: ProfileState

    data object Success: ProfileState
}