package com.example.projecttemplate.presentation.screen.local_profile

import androidx.lifecycle.viewModelScope
import com.example.projecttemplate.data.repository.LocalUserPrefsRepository
import com.example.projecttemplate.presentation.view_model.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LocalProfileViewModel @Inject constructor(
    private val repository: LocalUserPrefsRepository
) : BaseViewModel<LocalProfileSideEffect>(){

    val userData = repository.getUserData()

    fun onEvent(event: LocalProfileEvent){
        when(event){
            LocalProfileEvent.ClearUserData -> clearUserData()
        }
    }

    private fun clearUserData(){
       viewModelScope.launch {
           repository.clearUserData()
           sendEvent(LocalProfileSideEffect.NavigateToAddUser)
       }
    }
}