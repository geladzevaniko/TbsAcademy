package com.example.projecttemplate.domain.repository.register

import com.example.projecttemplate.domain.Resource
import com.example.projecttemplate.domain.model.register.RegisterResponseDomain
import com.example.projecttemplate.domain.model.register.RegisterUser
import kotlinx.coroutines.flow.Flow

interface RegisterRepository{
     fun register (user: RegisterUser) : Flow<Resource<RegisterResponseDomain>>
}