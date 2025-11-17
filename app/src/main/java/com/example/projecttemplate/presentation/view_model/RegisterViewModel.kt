package com.example.projecttemplate.presentation.view_model

import androidx.lifecycle.viewModelScope
import com.example.projecttemplate.data.remote.auth.utils.AuthResult
import com.example.projecttemplate.data.repository.AuthRepository
import com.example.projecttemplate.presentation.navigation.NavigationEvent
import kotlinx.coroutines.launch

class RegisterViewModel(private val repository: AuthRepository) : BaseViewModel() {

    fun register(email: String, password: String, onResult: (AuthResult) -> Unit){
        viewModelScope.launch {
            onResult(repository.register(email, password))
            val result = repository.register(email, password)

            if (result == AuthResult.SUCCESS){
                sendEvent(NavigationEvent.ToLogin)
            }
        }
    }
}