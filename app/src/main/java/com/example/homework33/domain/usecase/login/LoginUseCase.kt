package com.example.homework33.domain.usecase.login

import com.example.homework33.domain.common.Resource
import com.example.homework33.domain.model.login.LoginResponse
import com.example.homework33.domain.repository.login.LoginRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class LoginUseCase @Inject constructor(
    private val repository: LoginRepository
){
    suspend operator fun invoke(
        email: String,
        password: String,
    ) : Flow<Resource<LoginResponse>> {
        return repository.login(email, password)
    }
}