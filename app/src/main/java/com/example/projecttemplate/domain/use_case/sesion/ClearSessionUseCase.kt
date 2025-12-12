package com.example.projecttemplate.domain.use_case.sesion

import com.example.projecttemplate.domain.repository.sesion.SessionRepository
import javax.inject.Inject

class ClearSessionUseCase @Inject constructor(
    private val repository: SessionRepository
) {
    suspend operator fun invoke(){
        repository.clearSession()
    }
}