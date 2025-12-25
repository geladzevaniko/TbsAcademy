package com.example.projecttemplate.domain.use_case.datastore

import androidx.datastore.preferences.core.Preferences
import com.example.projecttemplate.domain.repository.datastore.DataStoreManager
import javax.inject.Inject

class RemovePreferencesUseCase @Inject constructor(
    private val repository: DataStoreManager
) {
    suspend operator fun invoke(
        keys: List<Preferences.Key<*>>
    ) {
        repository.removePreferences(keys)
    }
}
