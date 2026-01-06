package com.example.projecttemplate.domain.use_case.local_user

import com.example.projecttemplate.domain.model.local_user.LocalUser
import com.example.projecttemplate.domain.repository.login.LocalUserProtoRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetLocalUserUseCase @Inject constructor(
    private val repository: LocalUserProtoRepository
){
     operator fun invoke(): Flow<LocalUser>{
        return repository.getUser()
    }
}