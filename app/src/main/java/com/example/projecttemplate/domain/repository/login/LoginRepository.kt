package com.example.projecttemplate.domain.repository.login

import com.example.projecttemplate.domain.common.Resource
import com.example.projecttemplate.domain.model.login.LoginResponse
import com.example.projecttemplate.domain.model.login.LoginUser
import kotlinx.coroutines.flow.Flow

interface LoginRepository {
    fun login(loginUser: LoginUser) : Flow<Resource<LoginResponse>>
}