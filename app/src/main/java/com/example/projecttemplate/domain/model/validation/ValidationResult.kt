package com.example.projecttemplate.domain.model.validation

import androidx.annotation.StringRes

data class ValidationResult (
    val isValid: Boolean,
    @StringRes val messageRes: Int? = null
)