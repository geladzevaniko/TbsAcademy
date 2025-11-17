package com.example.projecttemplate.presentation.view_model

import androidx.lifecycle.viewModelScope
import com.example.projecttemplate.data.remote.auth.utils.AuthResult
import com.example.projecttemplate.data.repository.AuthRepository
import com.example.projecttemplate.presentation.navigation.NavigationEvent
import kotlinx.coroutines.launch

class LoginViewModel(private val repository: AuthRepository) : BaseViewModel() {
    fun login(email: String, password: String, rememberMe: Boolean, onResult: (AuthResult) -> Unit){
        viewModelScope.launch {
            onResult(repository.login(email, password, rememberMe))
            val result = repository.login(email, password, rememberMe)

            if (result == AuthResult.SUCCESS){
                sendEvent(NavigationEvent.ToHome)
            }
        }
    }
}