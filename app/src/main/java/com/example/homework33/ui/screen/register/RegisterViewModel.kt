package com.example.homework33.ui.screen.register

import com.example.homework33.domain.usecase.register.RegisterUseCase
import com.example.homework33.ui.screen.common.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject

@HiltViewModel
class RegisterViewModel @Inject constructor(
    private val registerUseCase: RegisterUseCase
)  : BaseViewModel<RegisterState, RegisterEvent, RegisterSideEffect>(RegisterState()){


    override fun onEvent(event: RegisterEvent) {
        when(event){
            is RegisterEvent.OnEmailChanged -> updateState { copy(email = event.email) }
            is RegisterEvent.OnPasswordChanged -> updateState { copy(password = event.password) }
            is RegisterEvent.Register -> register(event.email, event.password)
        }
    }

    private fun register(
        email: String,
        password: String
    ) {
        handleResponse(
            apiCall = { registerUseCase(email, password) },
            onSuccess = { emitSideEffect(RegisterSideEffect.NavigationToLogin) },
            onError = { updateState { copy(error = it) } },
            onLoading = { updateState { copy(loader = it.isLoading) } }
        )
    }

}