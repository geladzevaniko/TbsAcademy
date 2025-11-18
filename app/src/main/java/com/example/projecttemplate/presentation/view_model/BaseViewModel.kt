package com.example.projecttemplate.presentation.view_model

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.projecttemplate.presentation.base_side_effect.BaseSideEffect
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch

abstract class BaseViewModel<SE: BaseSideEffect> : ViewModel() {
    private val _sideEffect = MutableSharedFlow<SE>(extraBufferCapacity = 1)
    val sideEffect = _sideEffect.asSharedFlow()

    protected fun sendEvent(event: SE){
        viewModelScope.launch {
            _sideEffect.tryEmit(event)
        }
    }

}