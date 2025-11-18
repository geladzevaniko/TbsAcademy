package com.example.projecttemplate.presentation.screen.login

import androidx.lifecycle.viewModelScope
import com.example.projecttemplate.data.common.Resource
import com.example.projecttemplate.data.remote.auth.utils.AuthResult
import com.example.projecttemplate.data.repository.LoginRepository
import com.example.projecttemplate.presentation.navigation.NavigationEvent
import com.example.projecttemplate.presentation.view_model.BaseViewModel
import kotlinx.coroutines.launch

class LoginViewModel(private val repository: LoginRepository) : BaseViewModel<LoginSideEffect>() {

    fun onEvent(event: LoginEvent){
        when(event){
            is LoginEvent.Login -> login(email = event.email, password = event.password, rememberMe = event.rememberME)
        }
    }

    private fun login(email: String, password: String, rememberMe: Boolean){
        viewModelScope.launch {
            repository.login(email, password, rememberMe).collect {resource ->
                when (resource){
                    is Resource.Error-> sendEvent(LoginSideEffect.ShowError(errorMessage = resource.errorMessage))
                    is Resource.Loader<*> -> TODO()
                    is Resource.Success -> sendEvent(LoginSideEffect.NavigateToHome)
                }
            }
        }
    }
}