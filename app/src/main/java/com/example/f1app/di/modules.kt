package com.example.f1app.di

import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.f1app.features.login.application.LoginViewModel
import com.example.f1app.features.login.data.repository.LoginRepositoryImpl
import com.example.f1app.features.login.domain.repository.ILoginRepository
import com.example.f1app.features.login.domain.usecase.DoLoginUsecase
import org.koin.dsl.module
import org.koin.androidx.viewmodel.dsl.viewModel

val appModule = module{
    single<ILoginRepository> { LoginRepositoryImpl() }

    factory{ DoLoginUsecase(get()) }

    viewModel { LoginViewModel(get()) }

}