package com.example.projecttemplate.domain.use_case.register

import com.example.projecttemplate.domain.Resource
import com.example.projecttemplate.domain.model.register.RegisterResponseDomain
import com.example.projecttemplate.domain.model.register.RegisterUser
import com.example.projecttemplate.domain.repository.register.RegisterRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class RegisterUseCase @Inject constructor(
    private val repository: RegisterRepository
) {
    operator fun invoke(user: RegisterUser) : Flow<Resource<RegisterResponseDomain>> {
        return repository.register(user)
    }
}