package com.example.projecttemplate.domain.use_case.local_user

import com.example.projecttemplate.domain.model.local_user.LocalUser
import com.example.projecttemplate.domain.repository.login.LocalUserProtoRepository
import javax.inject.Inject

class SaveLocalUserUseCase @Inject constructor(
    private val repository: LocalUserProtoRepository
){
    suspend operator fun invoke(user: LocalUser){
        repository.saveUser(user)
    }
}