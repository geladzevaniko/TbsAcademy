package com.example.projecttemplate.presentation.screen.login

import androidx.lifecycle.viewModelScope
import com.example.projecttemplate.data.local.PreferencesKeys
import com.example.projecttemplate.domain.common.Resource
import com.example.projecttemplate.domain.model.validation.ValidationResult
import com.example.projecttemplate.domain.model.login.LoginUser
import com.example.projecttemplate.domain.use_case.datastore.RemovePreferencesUseCase
import com.example.projecttemplate.domain.use_case.datastore.SetPreferenceUseCase
import com.example.projecttemplate.domain.use_case.login.LoginUserUseCase
import com.example.projecttemplate.domain.use_case.login.LoginValidationUseCase
import com.example.projecttemplate.presentation.common.BaseViewModel
import com.example.projecttemplate.presentation.extension.toGenericString
import com.example.projecttemplate.presentation.screen.login.mapper.toDomain
import com.example.projecttemplate.presentation.screen.login.model.LoginModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val loginUserUseCase: LoginUserUseCase,
    private val loginValidationUseCase: LoginValidationUseCase,
    private val setPreferenceUseCase: SetPreferenceUseCase,
    private val removePreferencesUseCase: RemovePreferencesUseCase
) : BaseViewModel<LoginState, LoginEvent, LoginSideEffect>(LoginState()){

    override fun onEvent(event: LoginEvent) {
        when(event){
            is LoginEvent.LoginUser -> loginUser(event.loginUser)
        }
    }

    private fun loginUser(loginUser: LoginModel){
        if (validation(loginUser.toDomain())){
            viewModelScope.launch {
                loginUserUseCase(loginUser.toDomain()).collect { resource ->
                    when(resource){
                        is Resource.Error -> updateState { it.copy(error = resource.errorMessage) }
                        is Resource.Loader -> updateState { it.copy(loader = resource.isLoading) }
                        is Resource.Success -> {
                            if (loginUser.rememberMe){
                                setPreferenceUseCase(
                                    PreferencesKeys.TOKEN,
                                    resource.data.accessToken
                                )
                            }
                            sendSideEffect(LoginSideEffect.NavigateToHome)
                        }
                    }
                }
            }
        }
    }

    private fun validation(loginUser: LoginUser) : Boolean {
        when(val result = loginValidationUseCase(loginUser)){
            is ValidationResult.Error -> {
                sendSideEffect(LoginSideEffect.ShowErrorEvent(result.error.toGenericString()))
                return false
            }
            ValidationResult.Success -> return true
        }
    }

}