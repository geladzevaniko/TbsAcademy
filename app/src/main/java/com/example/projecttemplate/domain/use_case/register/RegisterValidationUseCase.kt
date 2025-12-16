package com.example.projecttemplate.domain.use_case.register

import com.example.projecttemplate.domain.model.register.RegisterUser
import com.example.projecttemplate.domain.model.register.RegisterValidationResult
import com.example.projecttemplate.domain.use_case.common.EmailValidationUseCase
import javax.inject.Inject

class RegisterValidationUseCase @Inject constructor(
    private val emailValidationUseCase: EmailValidationUseCase
) {

    operator fun invoke(user: RegisterUser): RegisterValidationResult{

        if (!emailValidationUseCase(user.email)) {
            return RegisterValidationResult.EmailInvalid
        }

        if (user.userName.length > 13){
            return RegisterValidationResult.UserNameIsLong
        }

        if (user.password != user.repeatPassword) {
            return RegisterValidationResult.PasswordMatchError
        }

        if (user.password.length < 6){
            return RegisterValidationResult.PasswordIsShort
        }


        return RegisterValidationResult.Success
    }
}