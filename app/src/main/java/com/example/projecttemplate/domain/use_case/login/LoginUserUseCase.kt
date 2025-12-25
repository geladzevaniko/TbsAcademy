package com.example.projecttemplate.domain.use_case.login

import com.example.projecttemplate.domain.common.Resource
import com.example.projecttemplate.domain.model.login.LoginResponse
import com.example.projecttemplate.domain.model.login.LoginUser
import com.example.projecttemplate.domain.repository.login.LoginRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class LoginUserUseCase @Inject constructor(
    private val repository: LoginRepository
) {
    operator fun invoke(loginUser: LoginUser) : Flow<Resource<LoginResponse>>{
        return repository.login(loginUser)
    }
}