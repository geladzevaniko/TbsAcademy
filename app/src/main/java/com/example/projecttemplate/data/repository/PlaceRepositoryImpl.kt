package com.example.projecttemplate.data.repository

import com.example.projecttemplate.data.common.HandleResponse
import com.example.projecttemplate.data.common.asResource
import com.example.projecttemplate.data.mapper.toDomain
import com.example.projecttemplate.data.remote.service.PlaceService
import com.example.projecttemplate.domain.common.Resource
import com.example.projecttemplate.domain.model.place.GetPlace
import com.example.projecttemplate.domain.repository.place.PlaceRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class PlaceRepositoryImpl @Inject constructor(
    private val service: PlaceService,
    private val handleResponse: HandleResponse
) : PlaceRepository{

    override suspend fun getPlaces(): Flow<Resource<List<GetPlace>>> {
        return handleResponse.safeApiCall {service.getPlaces()
        }.asResource { it.toDomain() }
    }

}