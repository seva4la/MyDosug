package com.example.mydosug.di

import com.example.mydosug.data.network.profile.PatchProfileDaraSource
import com.example.mydosug.data.network.profile.PatchProfileDataSourceImpl
import com.example.mydosug.data.repository.profile.ProfileRepositoryImpl
import com.example.mydosug.domain.repository.profile.ProfileRepository
import com.example.mydosug.domain.useCase.profileUseCases.GetUserUseCase
import com.example.mydosug.domain.useCase.profileUseCases.PatchUserUseCase
import com.example.mydosug.presentation.profile.ProfileViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val profileModule = module {

    single<PatchProfileDaraSource> {
        PatchProfileDataSourceImpl(get())
    }

    single<ProfileRepository> {
        ProfileRepositoryImpl(get(), get())
    }

    single<GetUserUseCase> {
        GetUserUseCase(get())
    }



    single<PatchUserUseCase> {
        PatchUserUseCase(get())
    }



    viewModel {
        ProfileViewModel(get(), get(),
            get())
    }

}