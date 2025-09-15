package com.example.f1app.features.login.domain.usecase

import com.example.f1app.features.login.domain.model.LoginModel
import com.example.f1app.features.login.domain.repository.ILoginRepository

class DoLoginUsecase(private val repository: ILoginRepository) {
    suspend operator fun invoke(username: String, password: String): LoginModel?{
        if(username.isBlank() || password.isBlank()) return null
        return repository.login(username,password)
    }
}