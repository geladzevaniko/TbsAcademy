package com.example.projecttemplate.domain.repository

import com.example.projecttemplate.domain.model.GetLocation

interface LocationRepository {
    suspend fun getLocation(): List<GetLocation>
}