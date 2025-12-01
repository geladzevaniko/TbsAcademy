package com.example.projecttemplate.presentation.screen.register

import com.example.projecttemplate.domain.model.auth.RegisterUser

sealed class RegisterEvent {
    data class Register(val registerModel: RegisterUser): RegisterEvent()
}