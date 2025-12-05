package com.example.projecttemplate.domain.user_case

import com.example.projecttemplate.domain.model.GetLocation
import com.example.projecttemplate.domain.repository.LocationRepository
import javax.inject.Inject

class GetLocationUseCase @Inject constructor(
    private val repository: LocationRepository
) {
    suspend operator fun invoke(): List<GetLocation>{
        return repository.getLocation()
    }
}