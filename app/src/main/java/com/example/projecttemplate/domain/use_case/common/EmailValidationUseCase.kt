package com.example.projecttemplate.domain.use_case.common

import javax.inject.Inject

class EmailValidationUseCase @Inject constructor(){
    operator fun invoke(email: String) : Boolean{
        val emailValidator = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$"
        return Regex(emailValidator).matches(email)
    }
}