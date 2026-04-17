package com.example.mydosug.di

import com.example.mydosug.data.api.UserApiService
import com.example.mydosug.data.local.sharedPref.AuthenticationSharedPrefDataSource
import com.example.mydosug.data.local.sharedPref.AuthenticationSharedPrefDataSourceImpl
import com.example.mydosug.data.network.auth.AuthUserDataSource
import com.example.mydosug.data.network.auth.AuthUserDataSourceImpl
import com.example.mydosug.data.network.auth.AuthentificationDataSource
import com.example.mydosug.data.network.auth.AuthentificationDataSourceImpl
import com.example.mydosug.data.network.auth.RegisterUserDataSource
import com.example.mydosug.data.network.auth.RegisterUserDataSourceImpl
import com.example.mydosug.data.network.profile.GetUserDataSource
import com.example.mydosug.data.network.profile.GetUserDataSourceImpl
import com.example.mydosug.data.network.profile.PatchProfileDaraSource
import com.example.mydosug.data.network.profile.PatchProfileDataSourceImpl
import com.example.mydosug.data.repository.auth.AuthenticationApiRepositoryImpl
import com.example.mydosug.data.repository.auth.AuthenticationRepositoryImpl
import com.example.mydosug.data.repository.auth.RegRepositoryImpl
import com.example.mydosug.data.repository.profile.ProfileRepositoryImpl
import com.example.mydosug.domain.repository.auth.AuthenticationApiRepository
import com.example.mydosug.domain.repository.auth.AuthenticationRepository
import com.example.mydosug.domain.repository.auth.RegRepository
import com.example.mydosug.domain.repository.profile.ProfileRepository
import com.example.mydosug.domain.useCase.authenticationUseCases.GetTokenUseCase
import com.example.mydosug.domain.useCase.authenticationUseCases.GetUserByTokenUseCase
import com.example.mydosug.domain.useCase.authenticationUseCases.PostUserAuthUseCase
import com.example.mydosug.domain.useCase.authenticationUseCases.RegisterUserUseCase
import com.example.mydosug.domain.useCase.authenticationUseCases.SaveTokenUseCase
import com.example.mydosug.domain.useCase.profileUseCases.GetUserUseCase
import com.example.mydosug.domain.useCase.profileUseCases.PatchUserUseCase
import com.example.mydosug.presentation.authentication.AuthViewModel
import com.example.mydosug.presentation.profile.ProfileViewModel
import com.example.mydosug.presentation.register.RegisterViewModel
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module
import retrofit2.Retrofit

val appModule = module {


    single {
        Json {
            ignoreUnknownKeys = true
            isLenient = true
        }
    }


    single {
        OkHttpClient.Builder()
            .build()
    }

    single {
        Retrofit.Builder()
            .baseUrl("http://10.0.2.2:8000/api/")
            .client(get())
            .addConverterFactory(
                get<Json>().asConverterFactory("application/json".toMediaType())
            )
            .build()
    }

    single<UserApiService> {
        get<Retrofit>().create(UserApiService::class.java)
    }

}
