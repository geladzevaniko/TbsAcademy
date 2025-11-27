package com.example.projecttemplate.presentation.screen.add_user

import android.util.Patterns
import androidx.lifecycle.viewModelScope
import com.example.projecttemplate.R
import com.example.projecttemplate.UsersPrefs
import com.example.projecttemplate.data.repository.LocalUserPrefsRepository
import com.example.projecttemplate.presentation.models.LocalUserItem
import com.example.projecttemplate.presentation.view_model.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AddUserViewModel @Inject constructor(
    private val repository: LocalUserPrefsRepository
) : BaseViewModel<AddUserSideEffect>(){

    val userData = repository.getUserData()

    fun onEvent(event: AddUserEvent){
        when(event){
            is AddUserEvent.SaveUser -> saveUser(event.userData)
            is AddUserEvent.ReadUserData -> readUserData(event.userData)
        }
    }


    private fun saveUser(userData: LocalUserItem) = with(userData){
        if (validation(userData)){
            viewModelScope.launch {
                repository.saveUserData(firstName, lastName, email)
            }
            sendEvent(AddUserSideEffect.ShowError(R.string.success_save))
        }
    }

    private fun readUserData(userData: UsersPrefs){
        if (userData.firstName.isBlank()){
            sendEvent(AddUserSideEffect.ShowError(R.string.error_user_data_empty))
        }else{
            sendEvent(AddUserSideEffect.NavigateToLocalProfile)
        }
    }

    private fun validation(userData: LocalUserItem) : Boolean = with(userData){
        val isEmailValid = Patterns.EMAIL_ADDRESS.matcher(email).matches()

        return if (firstName.isEmpty() || lastName.isEmpty() || email.isEmpty()){
            sendEvent(AddUserSideEffect.ShowError(R.string.error_empty_field))
            false
        }else if (!isEmailValid){
            sendEvent(AddUserSideEffect.ShowError(R.string.error_invalid_email))
            false
        }else{
            true
        }
    }

}