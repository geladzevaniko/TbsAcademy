package com.example.projecttemplate.presentation.screen.logged_user

import androidx.lifecycle.viewModelScope
import com.example.projecttemplate.data.data_store.preferences.GenDataStoreManager
import com.example.projecttemplate.data.data_store.preferences.PrefKeys
import com.example.projecttemplate.presentation.view_model.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoggedViewModel @Inject constructor(
    private val dataStoreManager: GenDataStoreManager
) : BaseViewModel<LoggedSideEffect>() {

    fun onEvent(event: LoggedEvent){
        when(event){
            LoggedEvent.LogOut -> logOut()
        }
    }

    private fun logOut(){
        viewModelScope.launch {
            dataStoreManager.remove(PrefKeys.TOKEN)
            sendEvent(LoggedSideEffect.NavigateToWelcome)
        }
    }
}