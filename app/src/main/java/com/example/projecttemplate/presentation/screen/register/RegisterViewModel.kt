package com.example.projecttemplate.presentation.screen.register

import com.example.projecttemplate.domain.model.ValidationResult
import com.example.projecttemplate.domain.model.register.RegisterUser
import com.example.projecttemplate.domain.use_case.register.RegisterValidationUseCase
import com.example.projecttemplate.presentation.common.BaseViewModel
import com.example.projecttemplate.presentation.extension.toGenericString
import com.example.projecttemplate.presentation.screen.register.mapper.toDomain
import com.example.projecttemplate.presentation.screen.register.model.RegisterModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class RegisterViewModel @Inject constructor(
    private val registerValidationUseCase: RegisterValidationUseCase
) : BaseViewModel<RegisterState, RegisterEvent, RegisterSideEffect>(
    RegisterState()
){

    override fun onEvent(event: RegisterEvent){
        when(event){
            is RegisterEvent.Register -> register(event.registerUser)
        }
    }

    private fun register(registerUser: RegisterModel){
        if (validation(registerUser.toDomain())){
            println("success")
        }
    }

    private fun validation(registerUser: RegisterUser) : Boolean{
        when (val result = registerValidationUseCase(registerUser)) {

            ValidationResult.Success -> return true

            is ValidationResult.Error -> {
                sendSideEffect(RegisterSideEffect.ShowErrorEvent(errorEvent = result.error.toGenericString()))
                return false
            }
        }
    }
}