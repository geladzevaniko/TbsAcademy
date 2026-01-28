package com.example.composetemplate.ui.screen.home

import com.example.composetemplate.domain.usecase.FetchLocationUseCase
import com.example.composetemplate.ui.common.BaseViewModel
import com.example.composetemplate.ui.screen.home.mapper.toPresentation
import com.example.composetemplate.ui.screen.home.model.HomeEvent
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class HomeViewModel  @Inject constructor(
    private val fetchLocationUseCase: FetchLocationUseCase
) : BaseViewModel<HomeState, HomeEvent, Unit>(HomeState()){

    init {
        fetchLocations()
    }

    override fun onEvent(event: HomeEvent) {
        when(event){
            is HomeEvent.ChangeTheme -> changeTheme(event.isDark)
        }
    }

     private fun fetchLocations(){
        handleResponse(
            apiCall = { fetchLocationUseCase() },
            onSuccess = { updateState { copy(locationList = it.toPresentation()) } },
            onError = {  updateState { copy(error = it) } },
            onLoading = { updateState { copy(isLoading = it.isLoading ) } }
        )
    }

    private fun changeTheme(isDark : Boolean){
        updateState { copy(isDark = isDark) }
    }
}