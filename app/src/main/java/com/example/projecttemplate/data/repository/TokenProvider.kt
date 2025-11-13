package com.example.projecttemplate.data.repository

import android.content.Context
import com.example.projecttemplate.data.data_store.DataStoreManager
import com.example.projecttemplate.data.data_store.dataStore
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.runBlocking

class TokenProvider(private val context: Context) {
    fun getToken(): String? =
        runBlocking {
            context.dataStore.data
                .map { prefs -> prefs[DataStoreManager.Companion.TOKEN_KEY] }
                .first()
        }
}