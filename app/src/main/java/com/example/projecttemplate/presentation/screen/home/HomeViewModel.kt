package com.example.projecttemplate.presentation.screen.home

import androidx.lifecycle.viewModelScope
import com.example.projecttemplate.domain.Resource
import com.example.projecttemplate.domain.use_case.habit.GetHabitUseCase
import com.example.projecttemplate.domain.use_case.logout.LogoutUseCase
import com.example.projecttemplate.domain.use_case.user.GetCurrentUserUseCase
import com.example.projecttemplate.presentation.common.BaseViewModel
import com.example.projecttemplate.presentation.screen.home.mapper.toPresentation
import com.example.projecttemplate.presentation.screen.home.model.HabitModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getHabitUseCase: GetHabitUseCase,
    private val logoutUseCase: LogoutUseCase,
    private val getCurrentUserUseCase: GetCurrentUserUseCase,
) : BaseViewModel<HomeState, HomeSideEffect>(HomeState()) {

    fun onEvent(event: HomeEvent){
        when(event){
            HomeEvent.LoadInformation -> loadInformation()
            HomeEvent.Logout -> logout()
        }
    }

    private fun loadInformation(){
        loadUser()
        loadHabits()
    }

    private fun loadHabits(){
        viewModelScope.launch {
            getHabitUseCase().collect { resource ->
                when(resource){
                    is Resource.Error -> updateState { it.copy(error = resource.errorMessage) }
                    is Resource.Loader -> updateState { it.copy(loader = resource.isLoading) }
                    is Resource.Success -> updateState { it.copy(habitList = resource.data.toPresentation()) }
                }
            }
        }
        loadUser()
    }

    private fun checkHabitAsDone(habitModel: HabitModel){

    }

    private fun logout(){
        viewModelScope.launch {
            logoutUseCase()
            sendSideEffect(HomeSideEffect.NavigateToLogin)
        }
    }

    private fun loadUser(){
        val user = getCurrentUserUseCase()
        user?.let {
            updateState { it.copy(user = user.toPresentation()) }
        }
    }
}