package com.example.projecttemplate.presentation.screen.splash

import androidx.lifecycle.viewModelScope
import com.example.projecttemplate.presentation.common.BaseViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class SplashViewModel : BaseViewModel<SplashState, SplashEvent, SplashSideEffect>
    (SplashState()){

    private var splashJob: Job? = null

    override fun onEvent(event: SplashEvent) {
        when(event){
            SplashEvent.OnStartSplash -> onStartSplash()
            SplashEvent.OnStopSplash -> onStopSplash()
        }
    }

    private fun onStartSplash(){
        splashJob = viewModelScope.launch {
            delay(SPLASH_DELAY)
            emitSideEffect(SplashSideEffect.NavigateToLogin)
        }
    }

    private fun onStopSplash(){
        splashJob?.cancel()
    }

    companion object{
        private const val SPLASH_DELAY = 1200L
    }

}