package com.example.projecttemplate.presentation.screen.register

import androidx.lifecycle.viewModelScope
import com.example.projecttemplate.data.common.Resource
import com.example.projecttemplate.data.repository.RegisterRepository
import com.example.projecttemplate.presentation.view_model.BaseViewModel
import kotlinx.coroutines.launch

class RegisterViewModel(private val repository: RegisterRepository) : BaseViewModel<RegisterSideEffect>() {

    fun onEvent(event: RegisterEvent){
        when(event){
            is RegisterEvent.Register -> register(event.email, event.password)
        }
    }

    private fun register(email: String, password: String){
        viewModelScope.launch {
            repository.register(email, password).collect {resource ->
                when (resource){
                    is Resource.Error-> sendEvent(RegisterSideEffect.ShowError(errorMessage = resource.errorMessage))
                    is Resource.Loader<*> -> TODO()
                    is Resource.Success -> sendEvent(RegisterSideEffect.NavigateToLogin)
                }
            }
        }
    }
}