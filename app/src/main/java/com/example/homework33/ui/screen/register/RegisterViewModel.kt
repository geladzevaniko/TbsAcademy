package com.example.homework33.ui.screen.register

import com.example.homework33.ui.screen.common.BaseViewModel

class RegisterViewModel : BaseViewModel<RegisterState, RegisterEvent, Unit>(RegisterState()){

    override fun onEvent(event: RegisterEvent) {
        when(event){
            is RegisterEvent.OnEmailChanged -> updateState { copy(email = event.email) }
            is RegisterEvent.OnPasswordChanged -> updateState { copy(password = event.password) }
        }
    }
}