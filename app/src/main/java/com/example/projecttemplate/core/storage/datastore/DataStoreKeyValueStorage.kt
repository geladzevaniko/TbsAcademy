package com.example.projecttemplate.core.storage.datastore

import androidx.datastore.preferences.core.Preferences
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class DataStoreKeyValueStorage @Inject constructor(
    private val dataStore: DataStore<Preferences>
) : KeyValueStorage {

    override suspend fun saveString(key: String, value: String) {
        dataStore.edit { prefs ->
            prefs[stringPreferencesKey(key)] = value
        }
    }

    override suspend fun saveLong(key: String, value: Long) {
        dataStore.edit { prefs ->
            prefs[longPreferencesKey(key)] = value
        }
    }

    override fun readString(key: String): Flow<String?> =
        dataStore.data.map { prefs ->
            prefs[stringPreferencesKey(key)]
        }

    override fun readLong(key: String): Flow<Long?> =
        dataStore.data.map { prefs ->
            prefs[longPreferencesKey(key)]
        }

    override suspend fun remove(key: String) {
        dataStore.edit { prefs ->
            prefs.remove(stringPreferencesKey(key))
            prefs.remove(longPreferencesKey(key))
        }
    }

    override suspend fun clear() {
        dataStore.edit { prefs ->
            prefs.clear()
        }
    }
}
