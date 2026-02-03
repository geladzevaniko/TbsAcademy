package com.example.register.data.remote.repository

import com.example.register.data.remote.mapper.toDomainSections
import com.example.core.domain.util.Resource
import com.example.register.domain.model.FieldModel
import com.example.core.data.remote.util.HandleResponse
import com.example.core.data.remote.util.asResource
import com.example.register.data.remote.service.FieldService
import com.example.register.domain.repository.FieldRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class FieldRepositoryImpl @Inject constructor(
    private val service: FieldService,
    private val handleResponse: HandleResponse
): FieldRepository {
    
    override suspend fun fetchField(): Flow<Resource<List<List<FieldModel>>>> {
        return handleResponse.safeApiCall { 
            service.fetchField()
        }.asResource { it.toDomainSections() }
    }
}