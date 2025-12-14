package com.example.projecttemplate.presentation.screen.map

import androidx.lifecycle.viewModelScope
import com.example.projecttemplate.domain.common.Resource
import com.example.projecttemplate.domain.use_case.location.GetCurrentLocationUseCase
import com.example.projecttemplate.domain.use_case.place.GetPlaceUseCase
import com.example.projecttemplate.presentation.common.BaseViewModel
import com.example.projecttemplate.presentation.screen.map.mapper.toPresentation
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MapViewModel @Inject constructor(
    private val getCurrentLocationUseCase: GetCurrentLocationUseCase,
    private val getPlaceUseCase: GetPlaceUseCase
) : BaseViewModel<MapState, MapSideEffect>(MapState()) {

    fun onEvent(event: MapEvent){
        when(event){
            MapEvent.FetchUserLocation -> fetchUserLocation()
            MapEvent.GetPlaces -> getPlaces()
        }
    }

    private fun fetchUserLocation() {
        viewModelScope.launch {
            val location = getCurrentLocationUseCase()
            location?.let {
                emitSideEffect(
                    MapSideEffect.ShowUserLocation(
                    latitude = location.latitude,
                    longitude = location.longitude
                ))
            }
        }
    }

    private fun getPlaces(){
        viewModelScope.launch {
            getPlaceUseCase().collect { resource ->
                when(resource){
                    is Resource.Error -> updateState { it.copy(error = resource.errorMessage) }
                    is Resource.Loader -> updateState { it.copy(loader = resource.isLoading) }
                    is Resource.Success -> updateState { it.copy(placesList = resource.data.toPresentation()) }
                }
            }
        }
    }
}
