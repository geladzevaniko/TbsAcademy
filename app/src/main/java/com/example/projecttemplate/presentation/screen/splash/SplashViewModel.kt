package com.example.projecttemplate.presentation.screen.splash

import androidx.lifecycle.viewModelScope
import com.example.projecttemplate.domain.use_case.logout.LogoutUseCase
import com.example.projecttemplate.presentation.common.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.gotrue.auth
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SplashViewModel @Inject constructor(
    private val supabase: SupabaseClient,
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
            delay(1200)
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

    private  fun autoLogin(): Boolean {
        return supabase.auth.currentSessionOrNull() != null
    }

}