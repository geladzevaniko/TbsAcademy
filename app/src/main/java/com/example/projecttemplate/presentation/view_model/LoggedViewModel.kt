package com.example.projecttemplate.presentation.view_model

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.projecttemplate.data.repository.AuthRepository
import kotlinx.coroutines.launch


class LoggedViewModel(private val repository: AuthRepository) : ViewModel() {

    suspend fun clearToken(){
        repository.clearToken()
    }

    fun autoLogin(onResult: (Boolean) -> Unit){
        viewModelScope.launch {
            onResult(repository.autoLogin())
        }
    }
}