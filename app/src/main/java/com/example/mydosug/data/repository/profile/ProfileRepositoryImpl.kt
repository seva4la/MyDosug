package com.example.mydosug.data.repository.profile

import com.example.mydosug.data.model.FavoriteLeisure
import com.example.mydosug.data.model.UserModel
import com.example.mydosug.data.model.UserPatchResponse
import com.example.mydosug.data.network.profile.GetUserDataSource
import com.example.mydosug.data.network.profile.PatchProfileDaraSource
import com.example.mydosug.domain.entity.FavoriteLeisureUI
import com.example.mydosug.domain.entity.UserModelUI
import com.example.mydosug.domain.repository.profile.ProfileRepository
import okhttp3.MultipartBody

class ProfileRepositoryImpl(
    val getUserDataSource: GetUserDataSource,
    val patchProfileDaraSource: PatchProfileDaraSource

): ProfileRepository {

    override suspend fun getUser(token: String): UserModelUI {
        val user: UserModel = getUserDataSource.getUser(token)
        return UserModelUI(
            id = user.id,
            username = user.username,
            firstName = user.firstName,
            lastName = user.lastName,
            birthDate = user.birthDate,
            age = user.age,
            gender = user.gender,
            bio = user.bio,
            city = user.city,
            avatar = user.avatar,
            favoriteLeisure = helpLeisure(user.favoriteLeisure),
            isProfileCompleted = user.isProfileCompleted
        )
    }

    override suspend fun patchUser(
        token: String,
        params: List<MultipartBody.Part>
    ): UserModelUI {
        val user: UserPatchResponse = patchProfileDaraSource.patchProfile(token, params)
        return UserModelUI(
            firstName = user.firstName,
            lastName = user.lastName,
            birthDate = user.birthDate,
            gender = user.gender,
            bio = user.bio,
            city = user.city,
            avatar = user.avatar,
            favoriteLeisure = helpLeisure(user.favoriteLeisure),
            isProfileCompleted = user.isProfileCompleted
        )
    }

    fun helpLeisure(leisure: List<FavoriteLeisure>?): List<FavoriteLeisureUI> {
        val result: MutableList<FavoriteLeisureUI> = mutableListOf()

        leisure?.forEach { item ->
            result.add(FavoriteLeisureUI(item.id, item.name))
        }

        return result.toList()
    }
}