package com.example.projecttemplate.domain.repository.register

import com.example.projecttemplate.domain.common.Resource
import com.example.projecttemplate.domain.model.register.Preregister
import kotlinx.coroutines.flow.Flow

interface PreregisterRepository {
    suspend fun preregister(preregister : Preregister) : Flow<Resource<Unit>>
}