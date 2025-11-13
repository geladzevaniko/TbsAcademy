package com.example.projecttemplate.presentation.view_model


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.projecttemplate.data.remote.auth.utils.AuthResult
import com.example.projecttemplate.data.repository.AuthRepository
import kotlinx.coroutines.launch


class AuthViewModel(private val repository: AuthRepository) : ViewModel() {

    fun register(email: String, password: String, onResult: (AuthResult) -> Unit){
        viewModelScope.launch {
            onResult(repository.register(email, password))
        }
    }

    fun login(email: String, password: String, onResult: (AuthResult) -> Unit){
        viewModelScope.launch {
            onResult(repository.login(email, password))
        }
    }

    fun checkAutoLogin(onResult: (Boolean) -> Unit){
        viewModelScope.launch {
            val token = repository.getToken()
            onResult(!token.isNullOrEmpty())
        }
    }

    fun clearToken(){
        viewModelScope.launch {
            repository.clearToken()
        }
    }

}