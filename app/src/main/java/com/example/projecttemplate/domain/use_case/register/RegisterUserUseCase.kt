package com.example.projecttemplate.domain.use_case.register

import com.example.projecttemplate.domain.common.Resource
import com.example.projecttemplate.domain.model.register.RegisterResponse
import com.example.projecttemplate.domain.model.register.RegisterUser
import com.example.projecttemplate.domain.repository.register.RegisterRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class RegisterUserUseCase @Inject constructor(
    private val repository: RegisterRepository
) {
    suspend operator fun invoke(registerUser: RegisterUser): Flow<Resource<RegisterResponse>>{
        return repository.register(registerUser)
    }
}