package com.example.projecttemplate.domain.repository.datastore

import kotlinx.coroutines.flow.Flow
import androidx.datastore.preferences.core.Preferences

interface DataStoreManager {
    suspend fun <T> getPreference(
        key: Preferences.Key<T>,
        defaultValue: T
    ): Flow<T>

    suspend fun <T> setPreference(
        key: Preferences.Key<T>,
        value: T
    )

    suspend fun removePreferences(
        keys: List<
                Preferences.Key<*>>
    )
}
