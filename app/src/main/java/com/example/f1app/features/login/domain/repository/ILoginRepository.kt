package com.example.f1app.features.login.domain.repository

import com.example.f1app.features.login.domain.model.LoginModel

interface ILoginRepository {
    suspend fun login(username: String, password: String): LoginModel?
}