package com.example.projecttemplate.presentation.screen.home

import androidx.lifecycle.viewModelScope
import com.example.projecttemplate.domain.common.Resource
import com.example.projecttemplate.domain.user_case.GetPostUseCase
import com.example.projecttemplate.domain.user_case.GetStoryUseCase
import com.example.projecttemplate.presentation.common.BaseViewModel
import com.example.projecttemplate.presentation.screen.home.mapper.toPresentation
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getStoryUseCase: GetStoryUseCase,
    private val getPostUseCase: GetPostUseCase
) : BaseViewModel<HomeState, HomeSideEffect>(HomeState()){

    fun onEvent(event: HomeEvent){
        when(event){
            HomeEvent.LoadStory -> loadStory()
            HomeEvent.LoadPost -> loadPost()
        }
    }

     private fun loadStory() {
        viewModelScope.launch {
            getStoryUseCase().collect { resource ->
                when(resource){
                    is Resource.Loader -> updateState { it.copy(isLoading = resource.isLoading) }
                    is Resource.Error -> updateState { it.copy(error = resource.errorMessage) }
                    is Resource.Success -> updateState { it.copy( storyList = resource.data.toPresentation()) }
                }
            }
        }
    }

    private fun loadPost() {
        viewModelScope.launch {
            getPostUseCase().collect { resource ->
                when(resource){
                    is Resource.Loader -> updateState { it.copy(isLoading = resource.isLoading) }
                    is Resource.Error -> updateState { it.copy(error = resource.errorMessage) }
                    is Resource.Success -> updateState { it.copy( postList = resource.data.toPresentation()) }
                }
            }
        }
    }

}