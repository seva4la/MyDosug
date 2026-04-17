package com.example.mydosug.di

import com.example.mydosug.data.network.auth.RegisterUserDataSource
import com.example.mydosug.data.network.auth.RegisterUserDataSourceImpl
import com.example.mydosug.data.repository.auth.RegRepositoryImpl
import com.example.mydosug.domain.repository.auth.RegRepository
import com.example.mydosug.domain.useCase.authenticationUseCases.RegisterUserUseCase
import com.example.mydosug.presentation.register.RegisterViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val regModule = module {

    single<RegisterUserDataSource> {
        RegisterUserDataSourceImpl(get())
    }

    single<RegRepository>{
        RegRepositoryImpl(get())
    }

    single<RegisterUserUseCase>{
        RegisterUserUseCase(get())
    }

    viewModel {
        RegisterViewModel(get(), get(),
            get(), get(), get())
    }

}