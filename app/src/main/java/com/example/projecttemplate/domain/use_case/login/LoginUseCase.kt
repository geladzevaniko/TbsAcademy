package com.example.projecttemplate.domain.use_case.login

import com.example.projecttemplate.domain.Resource
import com.example.projecttemplate.domain.model.login.LoginResponseDomain
import com.example.projecttemplate.domain.model.login.LoginUser
import com.example.projecttemplate.domain.repository.login.LoginRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class LoginUseCase @Inject constructor(
    private val repository: LoginRepository
) {
    operator fun invoke(user: LoginUser) : Flow<Resource<LoginResponseDomain>>{
        return repository.login(user)
    }
}