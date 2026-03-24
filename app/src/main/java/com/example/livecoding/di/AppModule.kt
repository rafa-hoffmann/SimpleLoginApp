package com.example.livecoding.di

import com.example.livecoding.data.repository.ILoginRepository
import com.example.livecoding.data.repository.LoginRepository
import com.example.livecoding.domain.LoginUseCase
import com.example.livecoding.ui.login.viewModel.LoginViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val appModule = module {

    single<ILoginRepository> {
        LoginRepository()
    }

    factory<LoginUseCase> {
        LoginUseCase(get())
    }

    viewModelOf(::LoginViewModel)
}