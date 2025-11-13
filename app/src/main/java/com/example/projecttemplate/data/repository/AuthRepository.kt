package com.example.projecttemplate.data.repository

import android.content.Context
import com.example.projecttemplate.data.data_store.DataStoreManager
import com.example.projecttemplate.data.remote.auth.models.AuthDto
import com.example.projecttemplate.data.remote.auth.models.ResponseAuthDto
import com.example.projecttemplate.data.remote.auth.network.HttpClient
import com.example.projecttemplate.data.remote.auth.utils.AuthResult
import kotlinx.coroutines.flow.Flow

class AuthRepository(private val context: Context) {

    private val dataStore = DataStoreManager(context)

    suspend fun register(email: String, password: String): AuthResult{
        return try {
            val response = HttpClient.api.register(AuthDto(email, password))
            if (response.isSuccessful) {
                val body: ResponseAuthDto? = response.body()
                if (body?.token != null) {
                    dataStore.saveToken(body.token)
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

    suspend fun login(email: String, password: String): AuthResult{
        return try {
            val response = HttpClient.api.login(AuthDto(email, password))
            if (response.isSuccessful) {
                val body: ResponseAuthDto? = response.body()
                if (body?.token != null) {
                    dataStore.saveToken(body.token)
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

    suspend fun getToken(): String?{
        return dataStore.getToken()
    }

    fun getTokenFlow(): Flow<String?> {
        return dataStore.tokenFlow
    }

    suspend fun clearToken() {
        dataStore.clearToken()
    }

}