package com.example.mydosug.domain.repository.profile

import com.example.mydosug.domain.entity.UserModelUI
import okhttp3.MultipartBody

interface ProfileRepository {

    suspend fun getUser(token: String): UserModelUI

    suspend fun patchUser(token: String, params: List<MultipartBody.Part>): UserModelUI

}