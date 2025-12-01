package com.example.projecttemplate.domain.repository

import com.example.projecttemplate.domain.Resource
import com.example.projecttemplate.domain.model.auth.AuthResponseModel
import com.example.projecttemplate.domain.model.auth.RegisterUser
import kotlinx.coroutines.flow.Flow

interface RegisterRepository {
    fun register(registerModel: RegisterUser) : Flow<Resource<AuthResponseModel>>
}