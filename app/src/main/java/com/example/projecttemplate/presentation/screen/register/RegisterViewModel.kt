package com.example.projecttemplate.presentation.screen.register

import androidx.lifecycle.viewModelScope
import com.example.projecttemplate.data.common.Resource
import com.example.projecttemplate.data.repository.RegisterRepository
import com.example.projecttemplate.presentation.view_model.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RegisterViewModel @Inject constructor(private val repository: RegisterRepository) : BaseViewModel<RegisterSideEffect>() {

    private val _state = MutableStateFlow(RegisterState())
    val state = _state.asStateFlow()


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
                    is Resource.Loader-> _state.update{it.copy(loader = resource.isLoading)}
                    is Resource.Success -> sendEvent(RegisterSideEffect.NavigateToLogin)
                }
            }
        }
    }
}