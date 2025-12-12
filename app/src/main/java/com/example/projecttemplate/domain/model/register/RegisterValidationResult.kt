package com.example.projecttemplate.domain.model.register

sealed interface RegisterValidationResult {
    data object EmailInvalid : RegisterValidationResult
    data object PasswordMatchError : RegisterValidationResult
    data object PasswordIsShort: RegisterValidationResult
    data object Success : RegisterValidationResult
}