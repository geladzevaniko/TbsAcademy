package com.example.projecttemplate.data.repository

import android.content.Context
import com.example.projecttemplate.data.data_store.DataStoreManager
import com.example.projecttemplate.data.remote.auth.models.AuthDto
import com.example.projecttemplate.data.remote.auth.models.ResponseAuthDto
import com.example.projecttemplate.data.remote.auth.network.HttpClient
import com.example.projecttemplate.data.remote.auth.utils.AuthResult

class AuthRepository(context: Context) {

    private val dataStore = DataStoreManager(context)

    suspend fun register(email: String, password: String): AuthResult{
        return try {
            val response = HttpClient.authApi.register(AuthDto(email, password))
            if (response.isSuccessful) {
                val body: ResponseAuthDto? = response.body()
                if (body?.token != null) {
                    AuthResult.SUCCESS
                } else if (body?.error != null) {
                    AuthResult.ERROR
                } else {
                    AuthResult.ERROR
                }
            } else {
                AuthResult.SERVER_ERROR
            }
        } catch (_: Exception) {
            AuthResult.CONNECTION_ERROR
        }
    }

    suspend fun login(email: String, password: String, rememberMe: Boolean): AuthResult{
        return try {
            val response = HttpClient.authApi.login(AuthDto(email, password))
            if (response.isSuccessful) {
                val body: ResponseAuthDto? = response.body()

                body?.token?.let { token ->
                    if (rememberMe) saveToken(token)
                    return AuthResult.SUCCESS
                }

                return AuthResult.ERROR
            } else {
                AuthResult.SERVER_ERROR
            }
        } catch (_: Exception) {
            AuthResult.CONNECTION_ERROR
        }
    }

    suspend fun saveToken(token: String){
        dataStore.saveToken(token)
    }

    suspend fun autoLogin(): Boolean {
        val token = dataStore.getToken()
        return !token.isNullOrEmpty()
    }

    suspend fun clearToken() {
        dataStore.clearToken()
    }

}