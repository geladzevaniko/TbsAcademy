package com.example.projecttemplate.presentation.screen.login

import android.util.Log
import androidx.lifecycle.viewModelScope
import com.example.projecttemplate.R
import com.example.projecttemplate.data.mapper.session.toDomain
import com.example.projecttemplate.domain.Resource
import com.example.projecttemplate.domain.use_case.common.EmailValidationUseCase
import com.example.projecttemplate.domain.use_case.login.LoginUseCase
import com.example.projecttemplate.domain.use_case.sesion.SaveSessionUseCase
import com.example.projecttemplate.presentation.common.BaseViewModel
import com.example.projecttemplate.presentation.screen.login.mapper.toDomain
import com.example.projecttemplate.presentation.screen.login.model.LoginModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val loginUseCase: LoginUseCase,
    private val emailValidationUseCase: EmailValidationUseCase,
    private val saveSessionUseCase: SaveSessionUseCase
) : BaseViewModel<LoginState, LoginSideEffect>(LoginState()) {


    fun onEvent(event: LoginEvent){
        when(event){
            is LoginEvent.Login -> login(event.loginUser)
        }
    }

    private fun login(loginUser: LoginModel){
        if (validation(loginUser)){
            viewModelScope.launch {
                loginUseCase(loginUser.toDomain()).collect { resource ->
                    when(resource){
                        is Resource.Error -> updateState { it.copy(error = resource.errorMessage) }
                        is Resource.Loader -> updateState { it.copy(loading = resource.isLoading) }
                        is Resource.Success -> {
                            sendSideEffect(LoginSideEffect.NavigateToHome)
                            val session = resource.data.session?.toDomain()
                            session?.let {
                                saveSessionUseCase(session)
                                Log.d("Saved token", "$session 0")
                            }
                            Log.d("Saved token", "$session 1")

                        }
                    }
                }
            }
        }
    }

    private fun validation(loginUser: LoginModel) : Boolean = with(loginUser){
        return if (email.isEmpty() || password.isEmpty()){
         sendSideEffect(LoginSideEffect.ShowErrorMessage(R.string.error_empty_field))
         false
        }else if (!emailValidationUseCase(email)){
            sendSideEffect(LoginSideEffect.ShowErrorMessage(R.string.error_invalid_email))
            false
        }else{
            true
        }
    }
}