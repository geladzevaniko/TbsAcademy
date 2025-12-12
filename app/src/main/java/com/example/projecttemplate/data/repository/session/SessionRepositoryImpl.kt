package com.example.projecttemplate.data.repository.session

import com.example.projecttemplate.core.storage.datastore.KeyValueStorage
import com.example.projecttemplate.core.storage.datastore.StorageKeys
import com.example.projecttemplate.data.local.model.session.Session
import com.example.projecttemplate.domain.repository.sesion.SessionRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import javax.inject.Inject

class SessionRepositoryImpl @Inject constructor(
    private val storage: KeyValueStorage
) : SessionRepository{

    override suspend fun saveSession(session: Session) = with(session){
        storage.saveString(StorageKeys.ACCESS_TOKEN, accessToken)
        storage.saveString(StorageKeys.REFRESH_TOKEN, refreshToken)
        storage.saveLong(StorageKeys.EXPIRES_AT, expiresAt)
    }

    override fun getSession(): Flow<Session?> =
        combine(
            storage.readString(StorageKeys.ACCESS_TOKEN),
            storage.readString(StorageKeys.REFRESH_TOKEN),
            storage.readLong(StorageKeys.EXPIRES_AT)
        ) { access, refresh, expires ->
            if (access != null && refresh != null && expires != null) {
                Session(
                    accessToken = access,
                    refreshToken = refresh,
                    expiresAt = expires
                )
            } else {
                null
            }
        }

    override suspend fun clearSession() {
        storage.clear()
    }

}