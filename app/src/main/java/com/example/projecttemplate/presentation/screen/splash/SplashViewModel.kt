package com.example.projecttemplate.presentation.screen.splash

import androidx.lifecycle.viewModelScope
import com.example.projecttemplate.presentation.common.BaseViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch

class SplashViewModel : BaseViewModel<Unit, SplashEvent, SplashSideEffect>(Unit) {

    private var splashJob : Job? = null

    override fun onEvent(event: SplashEvent) {
        when(event){
            SplashEvent.OnStartSplash -> onStartSplash()
            SplashEvent.OnStopSplash -> onStopSplash()
        }
    }

    private fun onStartSplash(){
        splashJob = viewModelScope.launch {
            emitSideEffect(SplashSideEffect.NavigateToHome)
        }
    }

    private fun onStopSplash(){
        splashJob?.cancel()
    }
}