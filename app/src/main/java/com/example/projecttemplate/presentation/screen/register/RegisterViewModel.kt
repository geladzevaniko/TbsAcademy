package com.example.projecttemplate.presentation.screen.register

import androidx.lifecycle.viewModelScope
import com.example.projecttemplate.R
import com.example.projecttemplate.domain.Resource
import com.example.projecttemplate.domain.model.register.RegisterUser
import com.example.projecttemplate.domain.model.register.RegisterValidationResult
import com.example.projecttemplate.domain.use_case.register.RegisterUseCase
import com.example.projecttemplate.domain.use_case.register.RegisterValidationUseCase
import com.example.projecttemplate.presentation.common.BaseViewModel
import com.example.projecttemplate.presentation.screen.register.model.RegisterModel
import com.example.projecttemplate.presentation.screen.register.RegisterSideEffect.*
import com.example.projecttemplate.presentation.screen.register.mapper.toDomain
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RegisterViewModel @Inject constructor(
    private val registerValidationUseCase: RegisterValidationUseCase,
    private val registerUseCase: RegisterUseCase
) : BaseViewModel<RegisterState, RegisterSideEffect>(RegisterState()) {


    fun onEvent(event: RegisterEvent){
        when(event){
            is RegisterEvent.Register -> register(event.registerUser)
        }
    }

    private fun register(registerUser: RegisterModel){
        if (validation(registerUser)){
            viewModelScope.launch {
                registerUseCase(registerUser.toDomain()).collect { resource ->
                    when(resource){
                        is Resource.Error -> updateState { it.copy(error = resource.errorMessage) }
                        is Resource.Loader -> updateState { it.copy(loading = resource.isLoading) }
                        is Resource.Success -> {
                            sendSideEffect(ShowErrorMessage(R.string.success_registration))
                            sendSideEffect(RegisterSideEffect.NavigateToLogin)
                        }
                    }
                }
            }
        }
    }

    private fun validation(registerUser: RegisterModel): Boolean = with(registerUser) {
        return if (
            email.isEmpty() ||
            password.isEmpty() ||
            userName.isEmpty() ||
            repeatPassword.isEmpty()
        ) {
            sendSideEffect(RegisterSideEffect.ShowErrorMessage(R.string.error_empty_field))
            false
        }else{
            handleValidationUseCase(registerUser.toDomain())
        }
    }

    private fun handleValidationUseCase(registerUser: RegisterUser): Boolean {
        return when (registerValidationUseCase(registerUser)) {
            RegisterValidationResult.EmailInvalid -> {
                sendSideEffect(ShowErrorMessage(R.string.error_invalid_email))
                false
            }

            RegisterValidationResult.PasswordMatchError -> {
                sendSideEffect(ShowErrorMessage(R.string.error_password_match))
                false
            }

            RegisterValidationResult.PasswordIsShort -> {
                sendSideEffect(ShowErrorMessage(R.string.error_password_is_short))
                false
            }

            RegisterValidationResult.UserNameIsLong -> {
                sendSideEffect(ShowErrorMessage(R.string.error_long_username))
                false
            }

            RegisterValidationResult.Success -> {
                true
            }

        }
    }

}