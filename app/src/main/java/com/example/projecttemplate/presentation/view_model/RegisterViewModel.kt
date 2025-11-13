package com.example.projecttemplate.presentation.view_model

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.projecttemplate.data.remote.auth.utils.AuthResult
import com.example.projecttemplate.data.repository.AuthRepository
import com.example.projecttemplate.data.repository.RegisterRepository
import kotlinx.coroutines.launch

class RegisterViewModel(private val repository: AuthRepository) : ViewModel() {

    fun register(email: String, password: String, onResult: (AuthResult) -> Unit){
        viewModelScope.launch {
            onResult(repository.register(email, password))
        }
    }
}