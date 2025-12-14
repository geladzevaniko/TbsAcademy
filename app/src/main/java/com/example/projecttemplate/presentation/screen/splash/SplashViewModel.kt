package com.example.projecttemplate.presentation.screen.splash

import androidx.lifecycle.viewModelScope
import com.example.projecttemplate.domain.use_case.location.CheckGpsEnabledUseCase
import com.example.projecttemplate.presentation.common.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SplashViewModel @Inject constructor(
    private var checkGpsEnabledUseCase: CheckGpsEnabledUseCase
) : BaseViewModel<SplashState, SplashSideEffect>(SplashState()) {

    private var splashJob: Job? = null

    fun onEvent(event: SplashEvent){
        when(event){
            SplashEvent.OnStartSplash -> onStartSplash()
            SplashEvent.OnStopSplash -> onStopSplash()
        }
    }

    private fun onStartSplash(){
        splashJob = viewModelScope.launch {
            if (checkGpsEnabledUseCase()){
                emitSideEffect(SplashSideEffect.NavigateToHome)
            }else{
                emitSideEffect(SplashSideEffect.ShowGpsDialog)
            }
        }
    }

    private fun onStopSplash(){
        splashJob?.cancel()
    }

}