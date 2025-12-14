package com.example.projecttemplate.domain.repository.location

import com.example.projecttemplate.domain.model.location.UserLocation

interface LocationDataSource {
    suspend fun getCurrentLocation(): UserLocation?
}