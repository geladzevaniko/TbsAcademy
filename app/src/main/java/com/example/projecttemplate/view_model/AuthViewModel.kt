package com.example.projecttemplate.view_model

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.projecttemplate.models.AuthResponse
import com.example.projecttemplate.models.UserItem
import com.example.projecttemplate.network.RetrofitInstance
import com.example.projecttemplate.utils.AuthResult
import kotlinx.coroutines.launch


class AuthViewModel : ViewModel() {

    fun register(email: String, password: String, onResult: (AuthResult) -> Unit){
        viewModelScope.launch {
            try {
                val response = RetrofitInstance.api.register(UserItem(email, password))

                if (response.isSuccessful){
                    val body: AuthResponse? = response.body()
                    if (body?.token != null){
                        onResult(AuthResult.SUCCESS)
                    }else if (body?.error != null){
                        onResult(AuthResult.ERROR)
                    }
                }else{
                    onResult(AuthResult.SERVER_ERROR)
                }
            } catch (e: Exception){
                onResult(AuthResult.CONNECTION_ERROR)
            }
        }
    }

    fun login(email: String, password: String, onResult: (AuthResult) -> Unit){
        viewModelScope.launch {
            try {
                val response = RetrofitInstance.api.login(UserItem(email, password))

                if (response.isSuccessful){
                    val body: AuthResponse? = response.body()
                    if (body?.token != null){
                        onResult(AuthResult.SUCCESS)
                    }else if (body?.error != null){
                        onResult(AuthResult.ERROR)
                    }
                }else{
                    onResult(AuthResult.SERVER_ERROR)
                }
            } catch (e: Exception){
                onResult(AuthResult.CONNECTION_ERROR)
            }
        }
    }
}