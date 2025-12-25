package com.example.projecttemplate.domain.use_case.login

import com.example.projecttemplate.domain.model.validation.ValidationError
import com.example.projecttemplate.domain.model.validation.ValidationResult
import com.example.projecttemplate.domain.model.login.LoginUser
import com.example.projecttemplate.domain.use_case.common.EmailValidationUseCase
import javax.inject.Inject

class LoginValidationUseCase @Inject constructor(
    private val emailValidationUseCase: EmailValidationUseCase
) {
    operator fun invoke(loginUser: LoginUser) : ValidationResult{

        if (loginUser.email.isEmpty() || loginUser.password.isEmpty()){
            return ValidationResult.Error(ValidationError.EMPTY_FIELD)
        }

        if (!emailValidationUseCase(loginUser.email)){
            return ValidationResult.Error(ValidationError.EMAIL_INVALID)
        }

        return ValidationResult.Success
    }
}