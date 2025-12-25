package com.example.projecttemplate.domain.use_case.datastore

import androidx.datastore.preferences.core.Preferences
import com.example.projecttemplate.domain.repository.datastore.DataStoreManager
import javax.inject.Inject

class SetPreferenceUseCase @Inject constructor(
    private val repository: DataStoreManager
) {
    suspend operator fun <T> invoke(
        key: Preferences.Key<T>,
        value: T
    ) {
        repository.setPreference(key, value)
    }
}
