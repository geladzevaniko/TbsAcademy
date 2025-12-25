package com.example.projecttemplate.domain.use_case.register

import com.example.projecttemplate.domain.model.validation.ValidationError
import com.example.projecttemplate.domain.model.validation.ValidationResult
import com.example.projecttemplate.domain.model.register.RegisterUser
import com.example.projecttemplate.domain.use_case.common.EmailValidationUseCase
import javax.inject.Inject

class RegisterValidationUseCase @Inject constructor(
    private val emailValidationUseCase: EmailValidationUseCase
) {

    operator fun invoke(user: RegisterUser): ValidationResult = with(user) {

        val passwordRegex = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d).{8,}$"

        if (
            firstName.isEmpty() ||
            lastName.isEmpty() ||
            email.isEmpty() ||
            department.isEmpty() ||
            password.isEmpty() ||
            phoneNumber.isEmpty() ||
            oneTimePassword.isEmpty() ||
            confirmPassword.isEmpty()
        ) {
            return ValidationResult.Error(ValidationError.EMPTY_FIELD)
        }

        if (!emailValidationUseCase(email)) {
            return ValidationResult.Error(ValidationError.EMAIL_INVALID)
        }

        if (password != confirmPassword) {
            return ValidationResult.Error(ValidationError.PASSWORDS_DO_NOT_MATCH)
        }

        if (password.length < PASSWORD_MIN_LENGTH) {
            return ValidationResult.Error(ValidationError.PASSWORD_SHORT)
        }

        if (!Regex(passwordRegex).matches(password)) {
            return ValidationResult.Error(ValidationError.PASSWORD_WEAK)
        }

        if (!privacyPolicy) {
            return ValidationResult.Error(ValidationError.PRIVACY_POLICY_NOT_ACCEPTED)
        }

        ValidationResult.Success
    }

    companion object{
        const val PASSWORD_MIN_LENGTH = 8
    }
}
