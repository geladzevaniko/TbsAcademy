package com.example.projecttemplate.freamwork.location

import android.annotation.SuppressLint
import android.content.Context
import com.example.projecttemplate.domain.model.location.UserLocation
import com.example.projecttemplate.domain.repository.location.LocationDataSource
import com.google.android.gms.location.LocationServices
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.suspendCancellableCoroutine
import javax.inject.Inject
import kotlin.coroutines.resume

class AndroidLocationDataSource @Inject constructor(
    @ApplicationContext private val context: Context
) : LocationDataSource{

    private val client = LocationServices.getFusedLocationProviderClient(context)

    @SuppressLint("MissingPermission")
    override suspend fun getCurrentLocation(): UserLocation? =
        suspendCancellableCoroutine { cont ->
            client.lastLocation
                .addOnSuccessListener { location ->
                    if (location != null) {
                        cont.resume(
                            UserLocation(
                                latitude = location.latitude,
                                longitude = location.longitude
                            )
                        )
                    } else {
                        cont.resume(null)
                    }
                }
                .addOnFailureListener {
                    cont.resume(null)
                }
        }

}