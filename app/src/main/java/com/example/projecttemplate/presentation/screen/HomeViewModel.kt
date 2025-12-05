package com.example.projecttemplate.presentation.screen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.projecttemplate.domain.model.GetLocation
import com.example.projecttemplate.domain.user_case.GetLocationUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getLocationUseCase: GetLocationUseCase
) : ViewModel(){
    private val _locations = MutableStateFlow<List<GetLocation>>(emptyList())
    val locations = _locations.asStateFlow()


    fun onEvent(event: HomeEvent){
        when(event){
            HomeEvent.LoadLocations -> loadLocations()
        }
    }

     private fun loadLocations() {
        viewModelScope.launch {
            _locations.value = getLocationUseCase()
            println("@@@ ${_locations.value}")
        }
    }
}