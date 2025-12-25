package com.example.projecttemplate.data.repository.register

import com.example.projecttemplate.data.remote.common.HandleResponse
import com.example.projecttemplate.data.remote.mapper.register.toData
import com.example.projecttemplate.data.remote.service.register.PreregisterService
import com.example.projecttemplate.domain.common.Resource
import com.example.projecttemplate.domain.model.register.Preregister
import com.example.projecttemplate.domain.repository.register.PreregisterRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class PreregisterRepositoryImpl @Inject constructor(
    private val service: PreregisterService,
    private val handleResponse: HandleResponse
) : PreregisterRepository{
    override suspend fun preregister(preregister: Preregister): Flow<Resource<Unit>> {
        return handleResponse.safeApiCall {
            service.preregister(preregister.toData())
        }
    }
}