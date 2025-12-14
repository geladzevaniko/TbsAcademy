package com.example.projecttemplate.domain.use_case.place

import com.example.projecttemplate.domain.common.Resource
import com.example.projecttemplate.domain.model.place.GetPlace
import com.example.projecttemplate.domain.repository.place.PlaceRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetPlaceUseCase @Inject constructor(
    private val repository: PlaceRepository
) {
    suspend operator fun invoke(): Flow<Resource<List<GetPlace>>>{
        return repository.getPlaces()
    }
}