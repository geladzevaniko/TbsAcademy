package com.example.projecttemplate.data.repository

import com.example.projecttemplate.data.data_store.DataStoreManager
import javax.inject.Inject

class SessionRepository @Inject constructor(private val dataStore: DataStoreManager) {

    suspend fun saveToken(token: String){
        dataStore.saveToken(token)
    }

    suspend fun clearToken(){
        dataStore.clearToken()
    }

    suspend fun getToken(): String?{
        return dataStore.getToken()
    }
}