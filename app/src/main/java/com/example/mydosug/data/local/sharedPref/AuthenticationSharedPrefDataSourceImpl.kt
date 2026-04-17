package com.example.mydosug.data.local.sharedPref

import android.content.Context
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKeys
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class AuthenticationSharedPrefDataSourceImpl(context: Context) :
    AuthenticationSharedPrefDataSource {

    private val masterKeyAlias = MasterKeys.getOrCreate(MasterKeys.AES256_GCM_SPEC)
    private val sharedPref = EncryptedSharedPreferences.create(
        FILE_NAME,
        masterKeyAlias,
        context,
        EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
        EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
    )


    override suspend fun getToken(): String {
        return sharedPref.getString(TOKEN, "").toString()
    }


    override suspend fun saveToken(token: String) {
        withContext(Dispatchers.IO) {
            sharedPref.edit().apply {
                putString(TOKEN, token)
                apply()
            }
        }
    }

    companion object {
        private const val TOKEN = "token"
        private const val FILE_NAME = "auth_pref"
    }
}