package com.example.projecttemplate.presentation.screen.register

import androidx.lifecycle.viewModelScope
import com.example.projecttemplate.data.remote.auth.utils.AuthResult
import com.example.projecttemplate.data.repository.RegisterRepository
import com.example.projecttemplate.presentation.view_model.BaseViewModel
import kotlinx.coroutines.launch

class RegisterViewModel(private val repository: RegisterRepository) : BaseViewModel<RegisterSideEffect>() {

    fun onEvent(event: RegisterEvent){
        when(event){
            is RegisterEvent.Register -> register(event.email, event.password)
        }
    }

    private fun register(email: String, password: String){
        viewModelScope.launch {
            val result = repository.register(email, password)

            if (result == AuthResult.SUCCESS){
                sendEvent(RegisterSideEffect.NavigateToLogin)
            }
        }
    }
}