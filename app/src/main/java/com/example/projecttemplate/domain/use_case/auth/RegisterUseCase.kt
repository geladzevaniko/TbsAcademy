package com.example.projecttemplate.domain.use_case.auth

import com.example.projecttemplate.domain.common.Resource
import com.example.projecttemplate.domain.model.auth.AuthResponseModel
import com.example.projecttemplate.domain.model.auth.RegisterUser
import com.example.projecttemplate.domain.repository.register.RegisterRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class RegisterUseCase @Inject constructor(
    private val repository: RegisterRepository
) {
    operator fun invoke(model: RegisterUser): Flow<Resource<AuthResponseModel>>{
        return repository.register(model)
    }
}