package com.example.projecttemplate.domain.model

sealed interface ValidationResult {
    data object Success : ValidationResult
    data class Error(val error: ValidationError) : ValidationResult
}