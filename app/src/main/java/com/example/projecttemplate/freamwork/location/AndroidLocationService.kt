package com.example.projecttemplate.freamwork.location

import android.content.Context
import android.location.LocationManager
import com.example.projecttemplate.domain.system.location.LocationService
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

class AndroidLocationService @Inject constructor(
    @ApplicationContext private var context: Context
) : LocationService{
    override fun isGpsEnable(): Boolean {
        val locationManager = context.getSystemService(Context.LOCATION_SERVICE) as LocationManager

        return locationManager.isProviderEnabled(LocationManager.GPS_PROVIDER)
    }
}