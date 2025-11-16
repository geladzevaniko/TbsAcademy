package com.example.projecttemplate.presentation.view_model

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.projecttemplate.data.remote.auth.utils.AuthResult
import com.example.projecttemplate.data.repository.AuthRepository
import kotlinx.coroutines.launch

class LoginViewModel(private val repository: AuthRepository) : ViewModel() {
    fun login(email: String, password: String, rememberMe: Boolean, onResult: (AuthResult) -> Unit){
        viewModelScope.launch {
            onResult(repository.login(email, password, rememberMe))
            val repository = repository.login(email, password, rememberMe)

//            when(repository)
        }
    }
}