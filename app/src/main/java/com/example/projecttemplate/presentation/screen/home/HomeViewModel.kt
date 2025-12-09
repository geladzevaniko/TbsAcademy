package com.example.projecttemplate.presentation.screen.home

import androidx.lifecycle.viewModelScope
import com.example.projecttemplate.domain.common.Resource
import com.example.projecttemplate.domain.user_case.GetStoryUseCase
import com.example.projecttemplate.presentation.common.BaseViewModel
import com.example.projecttemplate.presentation.screen.home.mapper.toPresentation
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getStoryUseCase: GetStoryUseCase
) : BaseViewModel<HomeState, HomeSideEffect>(HomeState()){

    fun onEvent(event: HomeEvent){
        when(event){
            HomeEvent.LoadLocations -> loadLocations()
        }
    }

     private fun loadLocations() {
        viewModelScope.launch {
            getStoryUseCase().collect { resource ->
                when(resource){
                    is Resource.Loader -> updateState { it.copy(isLoading = resource.isLoading) }
                    is Resource.Error -> updateState { it.copy(error = resource.errorMessage) }
                    is Resource.Success -> updateState { it.copy( locationList = resource.data.toPresentation()) }
                }
            }
        }
    }
}