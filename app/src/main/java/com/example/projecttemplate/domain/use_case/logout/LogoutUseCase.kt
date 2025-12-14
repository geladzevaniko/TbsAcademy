package com.example.projecttemplate.domain.use_case.logout

import com.example.projecttemplate.domain.repository.logout.LogoutRepository
import javax.inject.Inject

class LogoutUseCase @Inject constructor(
    private val repository: LogoutRepository
) {
    suspend operator fun invoke(){
        repository.logout()
    }
}