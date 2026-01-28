package com.example.composetemplate.domain.usecase

import com.example.composetemplate.domain.common.Resource
import com.example.composetemplate.domain.model.Location
import com.example.composetemplate.domain.repository.LocationRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class FetchLocationUseCase @Inject constructor(
    private val repository: LocationRepository
) {
    suspend operator fun invoke() : Flow<Resource<List<Location>>>{
        return repository.fetchLocation()
    }
}