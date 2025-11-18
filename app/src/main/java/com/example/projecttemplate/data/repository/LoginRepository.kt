package com.example.projecttemplate.data.repository

import android.content.Context
import android.util.Log
import com.example.projecttemplate.data.remote.auth.models.AuthDto
import com.example.projecttemplate.data.remote.auth.models.ResponseAuthDto
import com.example.projecttemplate.data.remote.auth.network.HttpClient
import com.example.projecttemplate.data.remote.auth.utils.AuthResult

class LoginRepository(context: Context) {

    val repository = SessionRepository(context)

    suspend fun login(email: String, password: String, rememberMe: Boolean): AuthResult{
        return try{
            val response = HttpClient.loginApi.login(AuthDto(email, password))
            if (response.isSuccessful){
                val body: ResponseAuthDto? = response.body()

                body?.token?.let { token ->
                    if (rememberMe) repository.saveToken(token)
                    return AuthResult.SUCCESS
                }
                return AuthResult.ERROR
            }else{
                AuthResult.SERVER_ERROR
            }
        }catch (_: Exception){
            AuthResult.CONNECTION_ERROR
        }
    }
}