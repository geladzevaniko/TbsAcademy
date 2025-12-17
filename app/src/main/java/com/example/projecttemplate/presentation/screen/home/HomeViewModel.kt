package com.example.projecttemplate.presentation.screen.home

import androidx.lifecycle.viewModelScope
import com.example.projecttemplate.domain.Resource
import com.example.projecttemplate.domain.use_case.habit.GetHabitUseCase
import com.example.projecttemplate.domain.use_case.habit.ClearDatabaseUseCase
import com.example.projecttemplate.domain.use_case.habit.DeleteHabitUseCase
import com.example.projecttemplate.domain.use_case.habit.UpdateHabitUseCase
import com.example.projecttemplate.domain.use_case.logout.LogoutUseCase
import com.example.projecttemplate.domain.use_case.user.GetCurrentUserUseCase
import com.example.projecttemplate.presentation.common.BaseViewModel
import com.example.projecttemplate.presentation.screen.home.mapper.toDomain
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
    private val updateHabitUseCase: UpdateHabitUseCase,
    private val clearDatabaseUseCase: ClearDatabaseUseCase,
    private val deleteHabitUseCase: DeleteHabitUseCase
) : BaseViewModel<HomeState, HomeSideEffect>(HomeState()) {

    fun onEvent(event: HomeEvent){
        when(event){
            HomeEvent.LoadInformation -> loadInformation()
            HomeEvent.Logout -> logout()
            is HomeEvent.CheckHabitAsDone -> updateHabitStatus(event.habit)
            is HomeEvent.DeleteHabit -> deleteHabit(event.habitId)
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

    private fun updateHabitStatus(habitModel: HabitModel){
        viewModelScope.launch {
            updateHabitUseCase(habitModel.toDomain())
        }
    }

    private fun logout(){
        viewModelScope.launch {
            logoutUseCase()
            clearDatabaseUseCase()
            sendSideEffect(HomeSideEffect.NavigateToLogin)
        }
    }

    private fun deleteHabit(habitId: String){
        viewModelScope.launch {
            deleteHabitUseCase(habitId)
        }
    }

    private fun loadUser(){
        val user = getCurrentUserUseCase()
        user?.let {
            updateState { it.copy(user = user.toPresentation()) }
        }
    }
}