package com.example.projecttemplate.data.repository


import com.example.projecttemplate.data.data_store.preferences.GenDataStoreManager
import com.example.projecttemplate.data.data_store.preferences.PrefKeys

import kotlinx.coroutines.runBlocking
import javax.inject.Inject

class TokenProvider @Inject constructor(private val dataStoreManager: GenDataStoreManager) {
    fun getToken(): String? =
        runBlocking {
            dataStoreManager.read(PrefKeys.TOKEN, "")
        }
}