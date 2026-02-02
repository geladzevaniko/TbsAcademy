package com.example.composetemplate.data.remote.mapper

import com.example.composetemplate.data.remote.dto.FieldDto
import com.example.composetemplate.domain.model.FieldModel

fun FieldDto.toDomain() =
    FieldModel(
        fieldId = fieldId,
        hint = hint,
        text = text,
        fieldType = fieldType,
        keyboard = keyboard,
        required = required,
        isActive = isActive,
        icon = icon,
    )

fun List<FieldDto>.toDomainList(): List<FieldModel> =
    this.map { it.toDomain() }

fun List<List<FieldDto>>.toDomainSections(): List<List<FieldModel>> =
    this.map { it.toDomainList() }
