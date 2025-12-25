package com.example.projecttemplate.presentation.screen.register.mapper

import com.example.projecttemplate.domain.model.register.Preregister
import com.example.projecttemplate.presentation.screen.register.model.PreregisterModel


fun PreregisterModel.toDomain() = Preregister(
    phoneNumber = "+995".plus(phoneNumber)
)