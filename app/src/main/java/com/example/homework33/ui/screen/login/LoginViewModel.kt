package com.example.homework33.ui.screen.login

import com.example.homework33.ui.screen.common.BaseViewModel

class LoginViewModel : BaseViewModel<LoginState, LoginEvent, Unit>(LoginState()){

    override fun onEvent(event: LoginEvent) {
        when(event){
            is LoginEvent.OnEmailChanged -> updateState { copy(email = event.email) }
            is LoginEvent.OnPasswordChanged -> updateState { copy(password = event.password) }
        }
    }
}