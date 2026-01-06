package com.example.projecttemplate.data.repository.usertoken


import com.example.projecttemplate.data.local.preferences.DataStoreManager
import com.example.projecttemplate.data.local.preferences.PrefKeys

import kotlinx.coroutines.runBlocking
import javax.inject.Inject

class TokenProvider @Inject constructor(private val dataStoreManager: DataStoreManager) {
    fun getToken(): String? =
        runBlocking {
            dataStoreManager.read(PrefKeys.TOKEN, "")
        }
}