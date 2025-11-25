package com.example.projecttemplate.presentation.screen.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.cachedIn
import com.example.projecttemplate.data.repository.UsersRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(private val repository: UsersRepository) : ViewModel() {

    val users = repository
        .getUsers()
        .cachedIn(viewModelScope)

}