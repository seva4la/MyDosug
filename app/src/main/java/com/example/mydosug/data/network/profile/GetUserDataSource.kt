package com.example.mydosug.data.network.profile

import com.example.mydosug.data.api.UserApiService
import com.example.mydosug.data.model.UserModel


interface GetUserDataSource{

    suspend fun getUser(token: String): UserModel

}

class GetUserDataSourceImpl(val api: UserApiService): GetUserDataSource {

    override suspend fun getUser(token: String): UserModel {
        return api.getUser(token)
    }


}