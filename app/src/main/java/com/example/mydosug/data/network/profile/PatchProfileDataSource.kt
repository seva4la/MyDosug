package com.example.mydosug.data.network.profile

import com.example.mydosug.data.api.UserApiService
import com.example.mydosug.data.model.UserModel
import com.example.mydosug.data.model.UserPatchResponse
import okhttp3.MultipartBody


interface PatchProfileDaraSource{

    suspend fun patchProfile(token: String, params: List<MultipartBody.Part>): UserPatchResponse

}

class PatchProfileDataSourceImpl(val api: UserApiService): PatchProfileDaraSource {

    override suspend fun patchProfile(token: String, params: List<MultipartBody.Part>): UserPatchResponse {
        return api.patchUser(token, params)
    }

}