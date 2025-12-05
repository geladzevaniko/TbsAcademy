package com.example.projecttemplate.data.repository

import com.example.projecttemplate.data.mapper.toDomain
import com.example.projecttemplate.data.service.LocationService
import com.example.projecttemplate.domain.model.GetLocation
import com.example.projecttemplate.domain.repository.LocationRepository
import javax.inject.Inject

class LocationRepositoryImpl @Inject constructor(
    private val locationService: LocationService
) : LocationRepository {

    override suspend fun getLocation(): List<GetLocation> {
        return locationService.getLocations()
            .map { it.toDomain() }
    }
}
