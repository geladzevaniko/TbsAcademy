package com.example.projecttemplate.domain.use_case.sesion

import com.example.projecttemplate.data.local.model.session.Session
import com.example.projecttemplate.domain.repository.sesion.SessionRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetSessionToken @Inject constructor(
    private val repository: SessionRepository
){
    operator fun invoke(): Flow<Session?>{
        return repository.getSession()
    }
}