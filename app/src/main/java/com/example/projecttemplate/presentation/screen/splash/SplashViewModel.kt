package com.example.projecttemplate.presentation.screen.splash

import androidx.lifecycle.viewModelScope
import com.example.projecttemplate.data.local.model.session.Session
import com.example.projecttemplate.domain.repository.sesion.SessionRepository
import com.example.projecttemplate.domain.use_case.sesion.ClearSessionUseCase
import com.example.projecttemplate.domain.use_case.sesion.GetSessionToken
import com.example.projecttemplate.presentation.common.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SplashViewModel @Inject constructor(
    private val getSessionToken: GetSessionToken,
    private val clearSessionUseCase: ClearSessionUseCase
) : BaseViewModel<SplashState, SplashSideEffect>
    (SplashState()){

    private var splashJob: Job? = null

     fun onEvent(event: SplashEvent) {
        when(event){
            SplashEvent.OnStartSplash -> onStartSplash()
            SplashEvent.OnStopSplash -> onStopSplash()
        }
    }


    private fun onStartSplash(){
        splashJob = viewModelScope.launch {
            if (autoLogin()){
                sendSideEffect(SplashSideEffect.NavigateToHome)
            }else{
                sendSideEffect(SplashSideEffect.NavigateToLogin)
            }
        }
    }

    private fun onStopSplash(){
        splashJob?.cancel()
    }

    private suspend  fun autoLogin() : Boolean {
        val session = getSessionToken().first()
        return session != null
    }

}