package com.example.projecttemplate.domain.use_case.auth

import android.util.Patterns
import com.example.projecttemplate.R
import com.example.projecttemplate.domain.model.auth.RegisterUser
import com.example.projecttemplate.domain.model.validation.ValidationResult
import javax.inject.Inject

class RegisterValidationUseCase @Inject constructor() {

    operator fun invoke(user: RegisterUser): ValidationResult {

        if (!Patterns.EMAIL_ADDRESS.matcher(user.email).matches()) {
            return ValidationResult(false, R.string.error_invalid_email)
        }

        if (user.password != user.repeatPassword) {
            return ValidationResult(false, R.string.error_password_match)
        }

        return ValidationResult(true)
    }
}
