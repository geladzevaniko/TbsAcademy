package com.example.projecttemplate.presentation.extension

import com.example.projecttemplate.R
import com.example.projecttemplate.domain.model.validation.ValidationError
import com.example.projecttemplate.presentation.util.GenericString

fun ValidationError.toGenericString(): GenericString {
    val resId = when (this) {
        ValidationError.EMPTY_FIELD -> {
            R.string.error_empty_field
        }
        ValidationError.EMAIL_INVALID -> {
            R.string.error_invalid_email
        }
        ValidationError.PASSWORD_WEAK -> { R.string.error_password_weak }
        ValidationError.PASSWORD_SHORT -> {R.string.error_password_short}
        ValidationError.PASSWORDS_DO_NOT_MATCH -> {
            R.string.error_passwords_not_match
        }
        ValidationError.PRIVACY_POLICY_NOT_ACCEPTED -> {
            R.string.error_privacy_policy
        }
    }
    return GenericString.StringResource(resId)
}
