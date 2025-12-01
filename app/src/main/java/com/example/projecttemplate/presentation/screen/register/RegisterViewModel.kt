package com.example.projecttemplate.presentation.screen.register

import androidx.lifecycle.viewModelScope
import com.example.projecttemplate.R
import com.example.projecttemplate.domain.Resource
import com.example.projecttemplate.domain.model.auth.RegisterUser
import com.example.projecttemplate.domain.use_case.auth.RegisterUseCase
import com.example.projecttemplate.domain.use_case.auth.RegisterValidationUseCase
import com.example.projecttemplate.presentation.view_model.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RegisterViewModel @Inject constructor(
    private val registerUseCase: RegisterUseCase,
    private val validateRegister: RegisterValidationUseCase
) : BaseViewModel<RegisterSideEffect>() {

    private val _state = MutableStateFlow(RegisterState())
    val state = _state.asStateFlow()


    fun onEvent(event: RegisterEvent){
        when(event){
            is RegisterEvent.Register -> register(event.registerModel)
        }
    }

    private fun register(registerField: RegisterUser) = with(registerField){
        if (validation(registerField)){
            viewModelScope.launch {
                registerUseCase(registerField).collect {resource ->
                    when (resource){
                        is Resource.Error-> sendEvent(RegisterSideEffect.ShowError(errorMessage = resource.errorMessage))
                        is Resource.Loader-> _state.update{it.copy(loader = resource.isLoading)}
                        is Resource.Success -> sendEvent(RegisterSideEffect.NavigateToLogin)
                    }
                }
            }
        }
    }

    private fun validation(field: RegisterUser) : Boolean = with(field){
        val validation = validateRegister(field)
        return if (field.email.isEmpty() ||  field.password.isEmpty() || repeatPassword.isEmpty()){
            sendEvent(RegisterSideEffect.ShowErrorMessage(R.string.error_empty_field))
            false
        }else if(field.email != "eve.holt@reqres.in"){
            sendEvent(RegisterSideEffect.ShowErrorMessage(R.string.error_wrong_email))
            false
        }else if (!validation.isValid){
            sendEvent(RegisterSideEffect.ShowErrorMessage(validation.messageRes!!))
            false
        }else{
            true
        }
    }
}