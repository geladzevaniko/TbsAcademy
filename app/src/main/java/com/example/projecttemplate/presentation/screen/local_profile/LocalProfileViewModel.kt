package com.example.projecttemplate.presentation.screen.local_profile

import androidx.lifecycle.viewModelScope
import com.example.projecttemplate.domain.use_case.local_user.ClearLocalUserUseCase
import com.example.projecttemplate.domain.use_case.local_user.GetLocalUserUseCase
import com.example.projecttemplate.presentation.common.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LocalProfileViewModel @Inject constructor(
    getLocalUserUseCase: GetLocalUserUseCase,
    private val clearLocalUserUseCase: ClearLocalUserUseCase
) : BaseViewModel<Unit, Unit, LocalProfileSideEffect>(Unit){

    val userData = getLocalUserUseCase()

    fun onEvent(event: LocalProfileEvent){
        when(event){
            LocalProfileEvent.ClearUserData -> clearUserData()
        }
    }

    private fun clearUserData(){
       viewModelScope.launch {
           clearLocalUserUseCase()
           emitSideEffect(LocalProfileSideEffect.NavigateToAddUser)
       }
    }
}