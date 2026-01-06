package com.example.projecttemplate.domain.repository.login

import com.example.projecttemplate.domain.model.local_user.LocalUser
import kotlinx.coroutines.flow.Flow

interface LocalUserProtoRepository {
    fun getUser(): Flow<LocalUser>
    suspend fun saveUser(user: LocalUser)
    suspend fun clearUser()
}