package com.example.projecttemplate.presentation.screen.my_events

import androidx.lifecycle.viewModelScope
import com.example.projecttemplate.domain.common.Resource
import com.example.projecttemplate.domain.use_case.event.GetEventUseCase
import com.example.projecttemplate.presentation.common.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MyEventsViewModel @Inject constructor(
    private val getEventUseCase: GetEventUseCase
) :  BaseViewModel<MyEventsState, MyEventsEvent, Unit>(MyEventsState()){


    override fun onEvent(event: MyEventsEvent) {
        when(event){
            MyEventsEvent.GetEventsDate -> getEventsDate()
        }
    }

    private fun getEventsDate(){
        viewModelScope.launch {
            getEventUseCase().collect { resource ->
                when(resource){
                    is Resource.Loader -> updateState { it.copy(isLoading = resource.isLoading) }
                    is Resource.Error -> updateState { it.copy(error = resource.errorMessage) }
                    is Resource.Success -> updateState { it.copy( eventsDateList = resource.data.map { it.startsAt }) }
                }
            }
        }
    }
}