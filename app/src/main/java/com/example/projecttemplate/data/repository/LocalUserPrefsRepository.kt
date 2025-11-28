package com.example.projecttemplate.data.repository

import com.example.projecttemplate.UsersPrefs
import com.example.projecttemplate.data.data_store.proto.ProtoDataStoreExtensions
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class LocalUserPrefsRepository @Inject constructor(
    private val dataStore: ProtoDataStoreExtensions
) {
    fun getUserData(): Flow<UsersPrefs> = dataStore.readUserData()

    suspend fun saveUserData(firstName: String, lastName: String, email: String){
        dataStore.saveUserData(firstName, lastName, email)
    }

    suspend fun clearUserData() = dataStore.clearUserData()
}