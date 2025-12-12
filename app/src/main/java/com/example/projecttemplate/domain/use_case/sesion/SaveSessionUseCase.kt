package com.example.projecttemplate.domain.use_case.sesion

import com.example.projecttemplate.data.local.model.session.Session
import com.example.projecttemplate.domain.repository.sesion.SessionRepository
import javax.inject.Inject

class SaveSessionUseCase @Inject constructor(
    private val repository: SessionRepository
){
    suspend operator fun invoke(session: Session){
        repository.saveSession(session)
    }
}