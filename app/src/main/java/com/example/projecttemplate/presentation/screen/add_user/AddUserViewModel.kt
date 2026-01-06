package com.example.projecttemplate.presentation.screen.add_user

import android.util.Patterns
import androidx.lifecycle.viewModelScope
import com.example.projecttemplate.R
import com.example.projecttemplate.UsersPrefs
import com.example.projecttemplate.domain.model.local_user.LocalUser
import com.example.projecttemplate.domain.use_case.local_user.GetLocalUserUseCase
import com.example.projecttemplate.domain.use_case.local_user.SaveLocalUserUseCase
import com.example.projecttemplate.presentation.common.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AddUserViewModel @Inject constructor(
    getLocalUserUseCase: GetLocalUserUseCase,
    private val saveLocalUserUseCase: SaveLocalUserUseCase
) : BaseViewModel<Unit, Unit, AddUserSideEffect>(Unit){

    val userData = getLocalUserUseCase()

    fun onEvent(event: AddUserEvent){
        when(event){
            is AddUserEvent.SaveUser -> saveUser(event.userData)
            is AddUserEvent.ReadUserData -> readUserData(event.userData)
        }
    }


    private fun saveUser(userData: LocalUser) = with(userData){
        if (validation(userData)){
            viewModelScope.launch {
                saveLocalUserUseCase(userData)
            }
            emitSideEffect(AddUserSideEffect.ShowError(R.string.success_save))
        }
    }

    private fun readUserData(userData: LocalUser){
        if (userData.firstName.isBlank()){
            emitSideEffect(AddUserSideEffect.ShowError(R.string.error_user_data_empty))
        }else{
            emitSideEffect(AddUserSideEffect.NavigateToLocalProfile)
        }
    }

    private fun validation(userData: LocalUser) : Boolean = with(userData){
        val isEmailValid = Patterns.EMAIL_ADDRESS.matcher(email).matches()

        return if (firstName.isEmpty() || lastName.isEmpty() || email.isEmpty()){
            emitSideEffect(AddUserSideEffect.ShowError(R.string.error_empty_field))
            false
        }else if (!isEmailValid){
            emitSideEffect(AddUserSideEffect.ShowError(R.string.error_invalid_email))
            false
        }else{
            true
        }
    }

}