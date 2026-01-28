package com.example.composetemplate.data.remote.repositoy

import com.example.composetemplate.data.remote.common.HandleResponse
import com.example.composetemplate.data.remote.common.asResource
import com.example.composetemplate.data.remote.mapper.toDomain
import com.example.composetemplate.data.remote.service.LocationService
import com.example.composetemplate.domain.common.Resource
import com.example.composetemplate.domain.model.Location
import com.example.composetemplate.domain.repository.LocationRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class LocationRepositoryImpl @Inject constructor(
    private val service: LocationService,
    private val handleResponse: HandleResponse
) : LocationRepository{
    override suspend fun fetchLocation(): Flow<Resource<List<Location>>> {
        return handleResponse.safeApiCall {
            service.fetchLocation()
        }.asResource { it.toDomain() }
    }
}