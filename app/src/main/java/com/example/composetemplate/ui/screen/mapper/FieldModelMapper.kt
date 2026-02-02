package com.example.composetemplate.ui.screen.mapper

import com.example.composetemplate.domain.model.FieldModel
import com.example.composetemplate.ui.screen.model.UiFieldModel

fun FieldModel.toPresentation() =
    UiFieldModel(
        fieldId = fieldId,
        hint = hint,
        text = text,
        fieldType = fieldType,
        keyboard = keyboard,
        required = required,
        isActive = isActive,
        icon = icon,
    )

fun List<FieldModel>.toPresentationList() = this.map { it.toPresentation() }

fun List<List<FieldModel>>.toPresentationSection() : List<List<UiFieldModel>> =
    this.map { it.toPresentationList() }