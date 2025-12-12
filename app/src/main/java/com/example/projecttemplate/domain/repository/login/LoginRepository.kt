package com.example.projecttemplate.domain.repository.login

import com.example.projecttemplate.domain.Resource
import com.example.projecttemplate.domain.model.login.LoginResponseDomain
import com.example.projecttemplate.domain.model.login.LoginUser
import kotlinx.coroutines.flow.Flow

interface LoginRepository{
    fun login(user: LoginUser) : Flow<Resource<LoginResponseDomain>>
}