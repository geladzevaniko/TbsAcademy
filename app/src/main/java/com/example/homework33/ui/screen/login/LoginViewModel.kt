package com.example.homework33.ui.screen.login

import com.example.homework33.domain.usecase.login.LoginUseCase
import com.example.homework33.ui.screen.common.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val loginUseCase: LoginUseCase
) : BaseViewModel<LoginState, LoginEvent, LoginSideEffect>(LoginState()){

    override fun onEvent(event: LoginEvent) {
        when(event){
            is LoginEvent.OnEmailChanged -> updateState { copy(email = event.email) }
            is LoginEvent.OnPasswordChanged -> updateState { copy(password = event.password) }
            is LoginEvent.Login -> login(event.email, event.password)
        }
    }

    private fun login(email: String, password: String){
        handleResponse(
            apiCall = { loginUseCase(email, password) },
            onSuccess = { emitSideEffect(LoginSideEffect.NavigationToHome) },
            onError = {  updateState { copy(error = it) } },
            onLoading = { updateState { copy(loader = it.isLoading) } }
        )
    }
}