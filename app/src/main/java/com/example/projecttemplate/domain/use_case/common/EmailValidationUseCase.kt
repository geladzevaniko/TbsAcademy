package com.example.projecttemplate.domain.use_case.common

import com.example.projecttemplate.domain.util.ValidationRegex
import javax.inject.Inject

class EmailValidationUseCase @Inject constructor(){
    operator fun invoke(email: String) : Boolean{
        return Regex(ValidationRegex.EMAIL).matches(email)
    }
}