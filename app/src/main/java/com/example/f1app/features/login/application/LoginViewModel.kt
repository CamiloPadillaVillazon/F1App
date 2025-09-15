package com.example.f1app.features.login.application

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.f1app.features.login.domain.model.LoginModel
import com.example.f1app.features.login.domain.usecase.DoLoginUsecase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch


sealed class LoginUiState {
    object Idle : LoginUiState()
    object Loading : LoginUiState()
    data class Success(val user: LoginModel) : LoginUiState()
    data class Error(val message: String) : LoginUiState()
}

class LoginViewModel(private val doLoginUseCase: DoLoginUsecase) : ViewModel() {
    private val _uiState = MutableStateFlow<LoginUiState>(LoginUiState.Idle)
    val uiState: StateFlow<LoginUiState> = _uiState

    fun login(username: String, password: String) {
        viewModelScope.launch {
            _uiState.value = LoginUiState.Loading
            val result = doLoginUseCase(username, password)
            _uiState.value = if (result != null){
                LoginUiState.Success(result)
            }else {
                LoginUiState.Error("Usuario o contraseña invalidos")
            }
        }
    }
}
