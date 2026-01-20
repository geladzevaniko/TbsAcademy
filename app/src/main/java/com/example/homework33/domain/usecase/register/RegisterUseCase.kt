package com.example.homework33.domain.usecase.register

import com.example.homework33.domain.common.Resource
import com.example.homework33.domain.model.register.RegisterResponse
import com.example.homework33.domain.repository.register.RegisterRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class RegisterUseCase @Inject constructor(
    private val repository: RegisterRepository
){
    suspend operator fun invoke(
        email: String,
        password: String,
    ) : Flow<Resource<RegisterResponse>> {
        return repository.login(email, password)
    }
}