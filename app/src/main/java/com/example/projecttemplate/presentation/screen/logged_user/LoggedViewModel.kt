package com.example.projecttemplate.presentation.screen.logged_user

import androidx.lifecycle.viewModelScope
import com.example.projecttemplate.data.repository.SessionRepository
import com.example.projecttemplate.presentation.view_model.BaseViewModel
import kotlinx.coroutines.launch

class LoggedViewModel(private val repository: SessionRepository) : BaseViewModel<LoggedSideEffect>() {

    fun onEvent(event: LoggedEvent){
        when(event){
            LoggedEvent.LogOut -> logOut()
        }
    }

    private fun logOut(){
        viewModelScope.launch {
            if (clearToken()){
                sendEvent(LoggedSideEffect.NavigateToWelcome)
            }
//            if (repository.getToken().isNullOrEmpty()){
//            }
        }
    }

    private suspend fun clearToken() : Boolean{
//        viewModelScope.launch {
//
//        }
        repository.clearToken()
        return true
    }
}