package com.example.projecttemplate.data.repository

import com.example.projecttemplate.data.local.proto.ProtoDataStoreExtensions
import com.example.projecttemplate.data.mapper.toDomain
import com.example.projecttemplate.domain.model.local_user.LocalUser
import com.example.projecttemplate.domain.repository.LocalUserProtoRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class LocalUserProtoRepositoryImpl @Inject constructor(
    private val dataStore: ProtoDataStoreExtensions
) : LocalUserProtoRepository{

    override fun getUser(): Flow<LocalUser> {
        return dataStore.read().map { it.toDomain() }
    }

    override suspend fun saveUser(user: LocalUser) {
        dataStore.update { prefs ->
            prefs.toBuilder()
                .setFirstName(user.firstName)
                .setLastName(user.lastName)
                .setEmail(user.email)
                .build()
        }
    }

    override suspend fun clearUser() {
        dataStore.clear()
    }
}