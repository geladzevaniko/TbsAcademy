package com.example.projecttemplate.domain.repository.place

import com.example.projecttemplate.domain.common.Resource
import com.example.projecttemplate.domain.model.place.GetPlace
import kotlinx.coroutines.flow.Flow

interface PlaceRepository {
    suspend fun getPlaces(): Flow<Resource<List<GetPlace>>>
}
