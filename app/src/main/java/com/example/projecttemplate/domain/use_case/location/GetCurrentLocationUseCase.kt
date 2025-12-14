package com.example.projecttemplate.domain.use_case.location

import com.example.projecttemplate.domain.model.location.UserLocation
import com.example.projecttemplate.domain.repository.location.LocationDataSource
import javax.inject.Inject

class GetCurrentLocationUseCase @Inject constructor(
    private val locationDataSource: LocationDataSource
) {
    suspend operator fun invoke(): UserLocation? {
        return locationDataSource.getCurrentLocation()
    }
}
