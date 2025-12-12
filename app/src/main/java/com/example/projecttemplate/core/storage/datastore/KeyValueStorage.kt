package com.example.projecttemplate.core.storage.datastore

import kotlinx.coroutines.flow.Flow

interface KeyValueStorage {
    suspend fun saveString(key: String, value: String)
    suspend fun saveLong(key: String, value: Long)

    fun readString(key: String): Flow<String?>
    fun readLong(key: String): Flow<Long?>

    suspend fun remove(key: String)
    suspend fun clear()
}