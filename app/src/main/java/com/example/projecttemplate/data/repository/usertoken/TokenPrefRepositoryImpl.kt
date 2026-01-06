package com.example.projecttemplate.data.repository.usertoken

import com.example.projecttemplate.data.local.preferences.DataStoreManager
import com.example.projecttemplate.data.local.preferences.PrefKeys
import com.example.projecttemplate.domain.repository.usertoken.TokenPrefRepository
import javax.inject.Inject

class TokenPrefRepositoryImpl @Inject constructor(
    private val dataStoreManager: DataStoreManager
) : TokenPrefRepository {
    override suspend fun saveToken(token: String) {
        dataStoreManager.save(PrefKeys.TOKEN, token)
    }

    override suspend fun getToken(): String? {
        return dataStoreManager.read(PrefKeys.TOKEN, "")
    }

    override suspend fun clearToken() {
        dataStoreManager.remove(PrefKeys.TOKEN)
    }
}