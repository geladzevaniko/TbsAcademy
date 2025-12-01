package com.example.projecttemplate.domain.repository

import com.example.projecttemplate.domain.Resource
import com.example.projecttemplate.domain.model.auth.AuthResponseModel
import com.example.projecttemplate.domain.model.auth.LoginUser
import kotlinx.coroutines.flow.Flow

interface LoginRepository {
    fun login(loginModel: LoginUser) : Flow<Resource<AuthResponseModel>>
}