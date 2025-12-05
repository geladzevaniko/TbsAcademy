package com.example.projecttemplate.data.local

import com.example.projecttemplate.data.local.entity.UsersEntity
import kotlinx.coroutines.flow.Flow

interface UsersLocalDataSource {
    suspend fun insertUsers(users: List<UsersEntity>)
    fun getUsers() : Flow<List<UsersEntity>>

    suspend fun deleteAll()

}