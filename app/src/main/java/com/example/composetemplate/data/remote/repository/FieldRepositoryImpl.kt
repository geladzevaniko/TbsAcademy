package com.example.composetemplate.data.remote.repository

import com.example.composetemplate.data.remote.common.HandleResponse
import com.example.composetemplate.data.remote.common.asResource
import com.example.composetemplate.data.remote.mapper.toDomain
import com.example.composetemplate.data.remote.mapper.toDomainSections
import com.example.composetemplate.data.remote.service.FieldService
import com.example.composetemplate.domain.common.Resource
import com.example.composetemplate.domain.model.FieldModel
import com.example.composetemplate.domain.repository.FieldRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class FieldRepositoryImpl @Inject constructor(
    private val service: FieldService,
    private val handleResponse: HandleResponse
): FieldRepository{
    
    override suspend fun fetchField(): Flow<Resource<List<List<FieldModel>>>> {
        return handleResponse.safeApiCall { 
            service.fetchField()
        }.asResource { it.toDomainSections() }
    }
}