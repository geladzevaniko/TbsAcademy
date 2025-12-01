package com.example.projecttemplate.presentation.screen.login

import androidx.lifecycle.viewModelScope
import com.example.projecttemplate.domain.Resource
import com.example.projecttemplate.domain.model.auth.LoginUser
import com.example.projecttemplate.domain.use_case.auth.LoginUseCase
import com.example.projecttemplate.domain.use_case.token_pref.SaveTokenUseCase
import com.example.projecttemplate.presentation.view_model.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject  constructor(
    private val loginUseCase: LoginUseCase,
    private val saveTokenUseCase: SaveTokenUseCase
) : BaseViewModel<LoginSideEffect>() {

    private val _state = MutableStateFlow(LoginState())
    val state = _state.asStateFlow()

    fun onEvent(event: LoginEvent){
        when(event){
            is LoginEvent.Login -> login(event.loginModel)
        }
    }

    private fun login(loginModel: LoginUser){
        viewModelScope.launch {
            loginUseCase(loginModel).collect {resource ->
                when (resource){
                    is Resource.Error-> sendEvent(LoginSideEffect.ShowError(errorMessage = resource.errorMessage))
                    is Resource.Loader -> _state.update { it.copy(loader = resource.isLoading) }
                    is Resource.Success -> {
                        if (loginModel.rememberMe){
                            saveTokenUseCase(resource.data.token!!)
                        }
                        sendEvent(LoginSideEffect.NavigateToHome)
                    }
                }
            }
        }

    }
}