package com.example.projecttemplate.domain.use_case.location

import com.example.projecttemplate.domain.system.location.LocationService
import javax.inject.Inject

class CheckGpsEnabledUseCase @Inject constructor(
    private val locationService: LocationService
) {
    operator fun invoke() : Boolean{
        return locationService.isGpsEnable()
    }
}