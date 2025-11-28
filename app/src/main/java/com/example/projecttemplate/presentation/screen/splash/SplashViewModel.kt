package com.example.projecttemplate.presentation.screen.splash


import androidx.lifecycle.viewModelScope
import com.example.projecttemplate.data.data_store.preferences.GenDataStoreManager
import com.example.projecttemplate.data.data_store.preferences.PrefKeys
import com.example.projecttemplate.presentation.view_model.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SplashViewModel @Inject constructor(
    private val dataStoreManager: GenDataStoreManager
): BaseViewModel<SplashSideEffect>() {

    private var splashJob: Job? = null

    fun onEvent(event: SplashEvent){
        when(event){
            SplashEvent.OnStartSplash -> onStartSplash()
            SplashEvent.OnStopSplash -> onStopSplash()
        }
    }

    private fun onStartSplash(){
        splashJob = viewModelScope.launch {
            delay(SPLASH_DELAY)
            if (autoLogin()){
                sendEvent(SplashSideEffect.NavigateToHome)
            }else{
                sendEvent(SplashSideEffect.NavigateToWelcome)
            }
        }
    }

    private suspend fun autoLogin(): Boolean{
        val token : String? = dataStoreManager.read(PrefKeys.TOKEN, "")
        return !token.isNullOrBlank()
    }

    private fun onStopSplash(){
        splashJob?.cancel()
    }

    companion object{
        private const val SPLASH_DELAY = 3000L
    }
}