package com.example.projecttemplate.presentation.screen.register

import com.example.projecttemplate.presentation.screen.register.model.PreregisterModel
import com.example.projecttemplate.presentation.screen.register.model.RegisterModel



sealed class RegisterEvent {
    data class Register(val registerUser: RegisterModel) : RegisterEvent()
    data class Preregister(val preregister: PreregisterModel) : RegisterEvent()
}