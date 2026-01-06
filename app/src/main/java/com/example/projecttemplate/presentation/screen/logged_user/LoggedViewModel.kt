package com.example.projecttemplate.presentation.screen.logged_user

import androidx.lifecycle.viewModelScope
import com.example.projecttemplate.domain.use_case.token_pref.ClearTokenUseCase
import com.example.projecttemplate.presentation.common.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoggedViewModel @Inject constructor(
    private val clearTokenUseCase: ClearTokenUseCase
) : BaseViewModel<Unit, Unit, LoggedSideEffect>(Unit) {

    fun onEvent(event: LoggedEvent){
        when(event){
            LoggedEvent.LogOut -> logOut()
        }
    }

    private fun logOut(){
        viewModelScope.launch {
            clearTokenUseCase()
            emitSideEffect(LoggedSideEffect.NavigateToWelcome)
        }
    }
}