package com.example.projecttemplate.presentation.screen

import androidx.lifecycle.viewModelScope
import com.example.projecttemplate.domain.common.Resource
import com.example.projecttemplate.domain.use_case.DeleteUsersUseCase
import com.example.projecttemplate.domain.use_case.GetUsersUseCase
import com.example.projecttemplate.domain.use_case.NetworkStatusUseCase
import com.example.projecttemplate.presentation.common.BaseViewModel
import com.example.projecttemplate.presentation.screen.mapper.toPresentation
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getUsersUseCase: GetUsersUseCase,
    private val networkStatusUseCase: NetworkStatusUseCase,
    private val deleteUsersUseCase: DeleteUsersUseCase
) : BaseViewModel<HomeState, HomeEvent, HomeSideEffect>(
    initialState = HomeState()
) {

    private val _networkState = MutableStateFlow(MainState())
    val networkState = _networkState.asStateFlow()



    override fun onEvent(event: HomeEvent) {
        when(event){
            HomeEvent.GetUsers -> getUser()
            HomeEvent.DeleteUsers -> deleteUsers()
        }
    }


    init {
        viewModelScope.launch {
            networkStatusUseCase().collect { online ->
                if (!online) {
                    _networkState.value = _networkState.value.copy(
                        isOnline = false,
                        isOfflineDialogVisible = true
                    )
                } else {
                    _networkState.value = _networkState.value.copy(
                        isOnline = true,
                        isOfflineDialogVisible = false
                    )
                }
            }
        }
    }

    private fun deleteUsers(){
        viewModelScope.launch {
            deleteUsersUseCase()
        }
    }

     private fun getUser(){
        viewModelScope.launch {
            networkStatusUseCase().collect { online ->
                if (online) {
                    getUsersUseCase().collect { resource->
                        when(resource){
                            is Resource.Loader -> updateState { it.copy(isLoading = resource.isLoading) }
                            is Resource.Success -> updateState { it.copy(users = resource.data.toPresentation()) }
                            is Resource.Error -> updateState { it.copy(error = resource.errorMessage) }
                        }
                    }
                }
            }

        }
    }
}

