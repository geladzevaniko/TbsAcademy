package com.example.projecttemplate.presentation.screen.event_details

import androidx.lifecycle.viewModelScope
import com.example.projecttemplate.domain.common.Resource
import com.example.projecttemplate.domain.use_case.event.GetEventUseCase
import com.example.projecttemplate.presentation.common.BaseViewModel
import com.example.projecttemplate.presentation.screen.home.HomeEvent
import com.example.projecttemplate.presentation.screen.home.HomeSideEffect
import com.example.projecttemplate.presentation.screen.home.HomeState
import com.example.projecttemplate.presentation.screen.home.mapper.toPresentation
import com.example.projecttemplate.presentation.screen.home.model.category.CategoryModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class EventDetailViewModel @Inject constructor(
    private val getEventUseCase: GetEventUseCase
) : BaseViewModel<EventDetailState, EventDetailEvent, EventDetailSideEffect>(EventDetailState()){

    override fun onEvent(event: EventDetailEvent) {
        when(event){
            is EventDetailEvent.LoadEventDetails -> loadEventDetails(event.eventId)
        }
    }

    private fun loadEventDetails(eventId : Int){
        viewModelScope.launch {
            getEventUseCase().collect { resource ->
                when(resource){
                    is Resource.Loader -> updateState { it.copy(isLoading = resource.isLoading) }
                    is Resource.Error -> updateState { it.copy(error = resource.errorMessage) }
                    is Resource.Success ->
                        updateState { it.copy( event = resource.data.firstOrNull { it.id ==  eventId}?.toPresentation()) }
                }
            }
        }
    }

}