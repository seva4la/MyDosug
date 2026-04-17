package com.example.mydosug.di

import com.example.mydosug.data.local.sharedPref.AuthenticationSharedPrefDataSource
import com.example.mydosug.data.local.sharedPref.AuthenticationSharedPrefDataSourceImpl
import com.example.mydosug.data.network.auth.AuthUserDataSource
import com.example.mydosug.data.network.auth.AuthUserDataSourceImpl
import com.example.mydosug.data.network.auth.AuthentificationDataSource
import com.example.mydosug.data.network.auth.AuthentificationDataSourceImpl
import com.example.mydosug.data.network.profile.GetUserDataSource
import com.example.mydosug.data.network.profile.GetUserDataSourceImpl
import com.example.mydosug.data.repository.auth.AuthenticationApiRepositoryImpl
import com.example.mydosug.data.repository.auth.AuthenticationRepositoryImpl
import com.example.mydosug.domain.repository.auth.AuthenticationApiRepository
import com.example.mydosug.domain.repository.auth.AuthenticationRepository
import com.example.mydosug.domain.useCase.authenticationUseCases.GetTokenUseCase
import com.example.mydosug.domain.useCase.authenticationUseCases.GetUserByTokenUseCase
import com.example.mydosug.domain.useCase.authenticationUseCases.PostUserAuthUseCase
import com.example.mydosug.domain.useCase.authenticationUseCases.SaveTokenUseCase
import com.example.mydosug.presentation.authentication.AuthViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val authModule = module {

    factory<AuthenticationSharedPrefDataSource> {
        AuthenticationSharedPrefDataSourceImpl(get() )
    }

    single<AuthenticationRepository>{
        AuthenticationRepositoryImpl(get())
    }

    single<GetTokenUseCase> {
        GetTokenUseCase(get())
    }

    single<AuthentificationDataSource>{
        AuthentificationDataSourceImpl(get())
    }

    single<AuthUserDataSource> {
        AuthUserDataSourceImpl(get())
    }

    single<AuthenticationApiRepository> {
        AuthenticationApiRepositoryImpl(get(), get())
    }

    single<GetUserByTokenUseCase> {
        GetUserByTokenUseCase(get())
    }


    single<PostUserAuthUseCase>{
        PostUserAuthUseCase(get())
    }

    single<SaveTokenUseCase> {
        SaveTokenUseCase(get())
    }

    single<GetUserDataSource> {
        GetUserDataSourceImpl(get())
    }

    viewModel {
        AuthViewModel(get(), get(),
            get(), get())
    }

}