package com.example.projecttemplate.presentation.screen.register

import androidx.lifecycle.viewModelScope
import com.example.projecttemplate.domain.common.Resource
import com.example.projecttemplate.domain.model.validation.ValidationResult
import com.example.projecttemplate.domain.model.register.RegisterUser
import com.example.projecttemplate.domain.use_case.register.PreregisterUseCase
import com.example.projecttemplate.domain.use_case.register.RegisterUserUseCase
import com.example.projecttemplate.domain.use_case.register.RegisterValidationUseCase
import com.example.projecttemplate.presentation.common.BaseViewModel
import com.example.projecttemplate.presentation.extension.toGenericString
import com.example.projecttemplate.presentation.screen.register.mapper.toDomain
import com.example.projecttemplate.presentation.screen.register.model.PreregisterModel
import com.example.projecttemplate.presentation.screen.register.model.RegisterModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RegisterViewModel @Inject constructor(
    private val registerUserUseCase: RegisterUserUseCase,
    private val registerValidationUseCase: RegisterValidationUseCase,
    private val preregisterUseCase: PreregisterUseCase
) : BaseViewModel<RegisterState, RegisterEvent, RegisterSideEffect>(
    RegisterState()
){

    override fun onEvent(event: RegisterEvent){
        when(event){
            is RegisterEvent.Register -> register(event.registerUser)
            is RegisterEvent.Preregister -> preregister(event.preregister)
        }
    }

    private fun preregister(preregister: PreregisterModel){
        if(preregister.phoneNumber.isNotEmpty()){
            viewModelScope.launch {
                preregisterUseCase(preregister.toDomain()).collect { resource ->
                    when(resource){
                        is Resource.Error -> updateState { it.copy(error = resource.errorMessage) }
                        is Resource.Loader -> updateState { it.copy(loader = resource.isLoading) }
                        is Resource.Success-> println("Success")
                    }
                }
            }
        }
    }

    private fun register(registerUser: RegisterModel){
        if (validation(registerUser.toDomain())){
            viewModelScope.launch {
                registerUserUseCase(registerUser.toDomain()).collect { resource ->
                    when(resource){
                        is Resource.Error -> updateState { it.copy(error = resource.errorMessage) }
                        is Resource.Loader -> updateState { it.copy(loader = resource.isLoading) }
                        is Resource.Success-> sendSideEffect(RegisterSideEffect.NavigateToLogin)
                    }
                }
            }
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