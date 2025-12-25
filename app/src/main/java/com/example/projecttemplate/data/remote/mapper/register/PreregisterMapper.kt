package com.example.projecttemplate.data.remote.mapper.register

import com.example.projecttemplate.data.remote.dto.register.PreregisterDto
import com.example.projecttemplate.domain.model.register.Preregister


fun Preregister.toData() = PreregisterDto(
    phoneNumber = phoneNumber
)