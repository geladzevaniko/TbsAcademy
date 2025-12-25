package com.example.projecttemplate.presentation.screen.splash

import android.util.Log
import androidx.lifecycle.viewModelScope
import com.example.projecttemplate.data.local.PreferencesKeys
import com.example.projecttemplate.domain.use_case.datastore.GetPreferenceUseCase
import com.example.projecttemplate.presentation.common.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SplashViewModel  @Inject constructor(
    private val getPreferenceUseCase: GetPreferenceUseCase
) : BaseViewModel<Unit, SplashEvent, SplashSideEffect>(Unit) {

    private var splashJob: Job? = null

    override fun onEvent(event: SplashEvent) {
        when(event){
            SplashEvent.OnStartSplash -> onStartSplash()
            SplashEvent.OnStopSplash -> onStopSplash()
        }
    }

    private fun onStartSplash(){
        splashJob = viewModelScope.launch {
            delay(1200)
            if (autLogin()){
                sendSideEffect(SplashSideEffect.NavigateToHome)
            }else{
                sendSideEffect(SplashSideEffect.NavigateToLogin)
            }
        }
    }

    private fun onStopSplash(){
        splashJob?.cancel()
    }


    private suspend fun autLogin(): Boolean {
        val savedToken = getPreferenceUseCase(
            PreferencesKeys.TOKEN,
            ""
        ).first()

        Log.d("SPLASH", "Saved token: $savedToken")
        println("@@@@ $savedToken")
        return savedToken.isNotEmpty()
    }

}