package com.example.projecttemplate.domain.use_case.datastore

import androidx.datastore.preferences.core.Preferences
import com.example.projecttemplate.domain.repository.datastore.DataStoreManager
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetPreferenceUseCase @Inject constructor(
    private val repository: DataStoreManager
) {
    suspend operator fun <T> invoke(
        key: Preferences.Key<T>,
        defaultValue: T
    ): Flow<T> {
        return repository.getPreference(key, defaultValue)
    }
}
