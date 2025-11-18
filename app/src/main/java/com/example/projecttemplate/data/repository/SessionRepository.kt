package com.example.projecttemplate.data.repository

import android.content.Context
import com.example.projecttemplate.data.data_store.DataStoreManager

class SessionRepository(context: Context) {
    private val dataStore = DataStoreManager(context)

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