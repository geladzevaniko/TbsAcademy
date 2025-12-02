package com.example.projecttemplate.presentation.common

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch

abstract class BaseViewModel<SideEffect> : ViewModel() {
    private val _sideEffect = MutableSharedFlow<SideEffect>(extraBufferCapacity = 1)
    val sideEffect = _sideEffect.asSharedFlow()

    protected fun sendEmit(event: SideEffect){
        viewModelScope.launch {
            _sideEffect.tryEmit(event)
        }
    }

}