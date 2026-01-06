package com.example.projecttemplate.domain.use_case.local_user

import com.example.projecttemplate.domain.repository.login.LocalUserProtoRepository
import javax.inject.Inject

class ClearLocalUserUseCase @Inject constructor(
    private val repository: LocalUserProtoRepository
){
    suspend operator fun invoke(){
        repository.clearUser()
    }
}