package com.example.projecttemplate.domain.repository.sesion

import com.example.projecttemplate.data.local.model.session.Session
import kotlinx.coroutines.flow.Flow

interface SessionRepository {
    suspend fun saveSession(session: Session)

    fun getSession() : Flow<Session?>

    suspend fun clearSession()
}