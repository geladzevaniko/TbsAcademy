package com.example.projecttemplate.domain.model.validation

enum class ValidationError {
    EMPTY_FIELD,
    EMAIL_INVALID,
    PASSWORD_WEAK,
    PASSWORD_SHORT,
    PASSWORDS_DO_NOT_MATCH,
    PRIVACY_POLICY_NOT_ACCEPTED
}