package com.example.projecttemplate.presentation.screen.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.projecttemplate.data.remote.users.models.UsersDto
import com.example.projecttemplate.data.repository.UsersRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class UsersViewModel(private val repository: UsersRepository) : ViewModel() {
    private val _userList = MutableStateFlow<List<UsersDto>>(emptyList())
    val userList = _userList.asStateFlow()

    private val _state = MutableStateFlow(HomeState())
    val state = _state.asStateFlow()

    fun loadUsers(){
        viewModelScope.launch {
            _state.update { it.copy(loader = true) }
            _userList.value = repository.getUsers()
            _state.update { it.copy(loader = false) }
        }
    }
}