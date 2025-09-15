package com.example.f1app.features.login.data.repository

import com.example.f1app.features.login.domain.model.LoginModel
import com.example.f1app.features.login.domain.repository.ILoginRepository

class LoginRepositoryImpl : ILoginRepository {
    override suspend fun login(username: String, password: String): LoginModel?{
        return if (username == "admin" && password == "1234") {
            LoginModel(username, token = "fake_token_123456")
        } else {
            null
        }
    }
}