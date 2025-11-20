package com.example.projecttemplate.presentation.screen.login

import androidx.lifecycle.viewModelScope
import com.example.projecttemplate.data.common.Resource
import com.example.projecttemplate.data.repository.LoginRepository
import com.example.projecttemplate.presentation.view_model.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject  constructor(private val repository: LoginRepository) : BaseViewModel<LoginSideEffect>() {

    private val _state = MutableStateFlow(LoginState())
    val state = _state.asStateFlow()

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
                    is Resource.Loader -> _state.update { it.copy(loader = resource.isLoading) }
                    is Resource.Success -> sendEvent(LoginSideEffect.NavigateToHome)
                }
            }
        }
    }
}