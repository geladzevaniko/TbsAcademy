package com.example.projecttemplate.presentation.screen.map

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import androidx.activity.result.contract.ActivityResultContracts
import androidx.annotation.RequiresPermission
import androidx.core.content.ContextCompat
import androidx.fragment.app.viewModels
import com.example.projecttemplate.R
import com.example.projecttemplate.databinding.FragmentMapBinding
import com.example.projecttemplate.presentation.common.BaseFragment
import com.example.projecttemplate.presentation.extensions.collectFlow
import com.example.projecttemplate.presentation.screen.bottom_sheet.BottomSheetFragment
import com.example.projecttemplate.presentation.screen.map.model.PlaceModel
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.Marker
import com.google.android.gms.maps.model.MarkerOptions
import dagger.hilt.android.AndroidEntryPoint


@AndroidEntryPoint
class MapFragment : BaseFragment<FragmentMapBinding>(
    bindingInflater = FragmentMapBinding::inflate
), OnMapReadyCallback {

    private lateinit var googleMap: GoogleMap
    private val viewModel: MapViewModel by viewModels()

    private var userMarker: Marker? = null
    private val placeMarkers = mutableListOf<Marker>()
    private var pendingPlaces: List<PlaceModel> = emptyList()


    private val locationPermissionLauncher =
        registerForActivityResult(
            ActivityResultContracts.RequestPermission()
        ) { isGranted ->
            if (isGranted) {
                viewModel.onEvent(MapEvent.FetchUserLocation)
            }
        }

    override fun bind() {
        viewModel.onEvent(MapEvent.GetPlaces)

        val mapFragment =
            childFragmentManager.findFragmentById(R.id.map) as SupportMapFragment
        mapFragment.getMapAsync(this)

        observes()
    }

    override fun observes() {
        collectState()
        collectSideEffect()
    }

    @RequiresPermission(allOf = [Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION])
    override fun onMapReady(map: GoogleMap) {
        googleMap = map

        googleMap.uiSettings.apply {
            isZoomControlsEnabled = true
            isZoomGesturesEnabled = true
            isScrollGesturesEnabled = true
            isRotateGesturesEnabled = true
            isTiltGesturesEnabled = true
        }

        googleMap.setOnMarkerClickListener { marker ->
            val place = marker.tag as? PlaceModel
                ?: return@setOnMarkerClickListener false


            val bottomSheet = BottomSheetFragment().apply {
                arguments = Bundle().apply {
                    putParcelable(PLACE, place)
                }
            }

            bottomSheet.show(
                parentFragmentManager,
                PLACE_BOTTOM_SHEET
            )

            true
        }

        if (hasLocationPermission()) {
            googleMap.isMyLocationEnabled = true
            viewModel.onEvent(MapEvent.FetchUserLocation)
        } else {
            locationPermissionLauncher.launch(
                Manifest.permission.ACCESS_FINE_LOCATION
            )
        }

        if (pendingPlaces.isNotEmpty()) {
            addPlaceMarkers(pendingPlaces)
        }
    }

    override fun onResume() {
        super.onResume()
        if (::googleMap.isInitialized && hasLocationPermission()) {
            viewModel.onEvent(MapEvent.FetchUserLocation)
        }
    }

    private fun collectState() {
        collectFlow(viewModel.state) { state ->
            handleState(state)
        }
    }

    private fun handleState(state: MapState) {
        pendingPlaces = state.placesList
        if (!::googleMap.isInitialized) return
        addPlaceMarkers(pendingPlaces)
    }

    private fun collectSideEffect() {
        collectFlow(viewModel.sideEffect) { sideEffect ->
            handleSideEffect(sideEffect)
        }
    }

    private fun handleSideEffect(sideEffect: MapSideEffect) {
        when (sideEffect) {
            is MapSideEffect.ShowUserLocation -> {
                val latLng = LatLng(
                    sideEffect.latitude,
                    sideEffect.longitude
                )

                userMarker?.remove()

                userMarker = googleMap.addMarker(
                    MarkerOptions()
                        .position(latLng)
                        .title(getString(R.string.your_location))
                )

                googleMap.animateCamera(
                    CameraUpdateFactory.newLatLngZoom(latLng, 15f)
                )
            }
        }
    }

    private fun addPlaceMarkers(places: List<PlaceModel>) {
        placeMarkers.forEach { it.remove() }
        placeMarkers.clear()

        places.forEach { place ->
            val marker = googleMap.addMarker(
                MarkerOptions()
                    .position(
                        LatLng(place.latitude, place.longitude)
                    )
                    .title(place.title)
                    .snippet(place.description)
            )

            marker?.let {
                placeMarkers.add(it)
                it.tag = place
            }
        }
    }

    private fun hasLocationPermission(): Boolean {
        return ContextCompat.checkSelfPermission(
            requireContext(),
            Manifest.permission.ACCESS_FINE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED
    }

    companion object{
        const val PLACE = "place"
        const val PLACE_BOTTOM_SHEET = "PlaceBottomSheet"
    }
}
