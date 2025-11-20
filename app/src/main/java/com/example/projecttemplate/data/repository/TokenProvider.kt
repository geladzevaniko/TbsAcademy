package com.example.projecttemplate.data.repository


import com.example.projecttemplate.data.data_store.DataStoreManager

import kotlinx.coroutines.runBlocking
import javax.inject.Inject

class TokenProvider @Inject constructor(private val dataStoreManager: DataStoreManager) {
    fun getToken(): String? =
        runBlocking {
            dataStoreManager.getToken()
        }
}