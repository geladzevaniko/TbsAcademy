package com.example.projecttemplate.data.data_store.preferences

import android.content.Context
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import javax.inject.Inject

val Context.dataStore by preferencesDataStore("app_prefs")
class GenDataStoreManager @Inject constructor(
    @ApplicationContext private val context: Context){

    suspend fun <T> save(key: Preferences.Key<T>, value: T){
        context.dataStore.edit { it[key] = value}
    }

    suspend fun <T> read(key: Preferences.Key<T>, default: T): T{
        return context.dataStore.data
            .map { prefs -> prefs[key] ?: default }
            .first()
    }

    suspend fun <T> remove(key: Preferences.Key<T>) {
        context.dataStore.edit { it.remove(key) }
    }
}