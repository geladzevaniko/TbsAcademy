package com.example.projecttemplate.domain.use_case.auth

import com.example.projecttemplate.domain.common.Resource
import com.example.projecttemplate.domain.model.auth.AuthResponseModel
import com.example.projecttemplate.domain.model.auth.LoginUser
import com.example.projecttemplate.domain.repository.login.LoginRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class LoginUseCase  @Inject constructor(
    private val repository: LoginRepository
) {
    operator fun invoke(model: LoginUser) : Flow<Resource<AuthResponseModel>>{
        return repository.login(model)
    }
}