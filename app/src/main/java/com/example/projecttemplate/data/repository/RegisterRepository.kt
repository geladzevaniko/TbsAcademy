package com.example.projecttemplate.data.repository

import com.example.projecttemplate.data.remote.auth.models.AuthDto
import com.example.projecttemplate.data.remote.auth.models.ResponseAuthDto
import com.example.projecttemplate.data.remote.auth.network.RegisterService
import com.example.projecttemplate.data.remote.auth.utils.AuthResult

class RegisterRepository(private val api: RegisterService) {
    suspend fun register(email: String, password: String) : AuthResult{
        return try {
            val response = api.register(AuthDto(email, password))
            if (response.isSuccessful){
                val body: ResponseAuthDto? = response.body()
                if (body?.token != null){
                    AuthResult.SUCCESS
                }else if (body?.error != null){
                    AuthResult.ERROR
                }else{
                    AuthResult.ERROR
                }
            }else{
                AuthResult.ERROR
            }
        } catch (_: Exception) {
            AuthResult.CONNECTION_ERROR
        }
    }
}