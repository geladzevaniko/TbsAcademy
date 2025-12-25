package com.example.projecttemplate.presentation.screen.home

import androidx.lifecycle.viewModelScope
import com.example.projecttemplate.data.local.PreferencesKeys
import com.example.projecttemplate.domain.common.Resource
import com.example.projecttemplate.domain.use_case.datastore.RemovePreferencesUseCase
import com.example.projecttemplate.domain.use_case.event.GetEventUseCase
import com.example.projecttemplate.presentation.common.BaseViewModel
import com.example.projecttemplate.presentation.screen.home.mapper.toPresentation
import com.example.projecttemplate.presentation.screen.home.model.category.CategoryModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getEventUseCase: GetEventUseCase,
    private val removePreferencesUseCase: RemovePreferencesUseCase
) : BaseViewModel<HomeState, HomeEvent, HomeSideEffect>(HomeState()){

    init {
        updateState { it.copy(categoryList = listOf(
            CategoryModel(
                title = "Team Building",
                eventCount = 5
            ),
            CategoryModel(
                title = "Sports",
                eventCount = 5
            ),
            CategoryModel(
                title = "WorksShop",
                eventCount = 5
            ),
            CategoryModel(
                title = "WorksShop",
                eventCount = 5
            ),
            CategoryModel(
                title = "WorksShop",
                eventCount = 5
            ),
            CategoryModel(
                title = "WorksShop",
                eventCount = 5
            ),
        )) }

//        viewModelScope.launch {
//            removePreferencesUseCase(listOf(PreferencesKeys.TOKEN))
//        }
    }

    override fun onEvent(event: HomeEvent) {
        when(event){
            HomeEvent.LoadEvents -> loadEvents()
        }
    }

    private fun loadEvents(){
        viewModelScope.launch {
            getEventUseCase().collect { resource ->
                when(resource){
                    is Resource.Loader -> updateState { it.copy(isLoading = resource.isLoading) }
                    is Resource.Error -> updateState { it.copy(error = resource.errorMessage) }
                    is Resource.Success -> updateState { it.copy( eventList = resource.data.take(LAST_THREE).toPresentation()) }
                }
            }
        }
    }

    companion object{
        const val LAST_THREE = 3
    }
}