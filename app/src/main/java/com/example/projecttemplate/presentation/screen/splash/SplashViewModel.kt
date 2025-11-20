package com.example.projecttemplate.presentation.screen.splash


import androidx.lifecycle.viewModelScope
import com.example.projecttemplate.data.repository.SessionRepository
import com.example.projecttemplate.presentation.view_model.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SplashViewModel @Inject constructor(private val repository: SessionRepository): BaseViewModel<SplashSideEffect>() {

    private var splashJob: Job? = null
    private var isSplashRunning = false

    fun onEvent(event: SplashEvent){
        when(event){
            SplashEvent.OnStartSplash -> onStartSplash()
            SplashEvent.OnStopSplash -> onStopSplash()
        }
    }

    private fun onStartSplash(){
        if (isSplashRunning) return
        isSplashRunning = true

        splashJob = viewModelScope.launch {
            delay(SPLASH_DELAY)
            if (autoLogin()){
                sendEvent(SplashSideEffect.NavigateToHome)
            }else{
                sendEvent(SplashSideEffect.NavigateToWelcome)
            }
        }
        isSplashRunning = false
    }

    private suspend fun autoLogin(): Boolean{
        val token = repository.getToken()
        return !token.isNullOrEmpty()
    }

    private fun onStopSplash(){
        splashJob?.cancel()
        splashJob = null
    }

    companion object{
        private const val SPLASH_DELAY = 3000L
    }
}