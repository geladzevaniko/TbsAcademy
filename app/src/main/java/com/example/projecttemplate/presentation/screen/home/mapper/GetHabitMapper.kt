package com.example.projecttemplate.presentation.screen.home.mapper

import com.example.projecttemplate.domain.model.habit.GetHabit
import com.example.projecttemplate.presentation.extensions.toUiString
import com.example.projecttemplate.presentation.screen.home.model.HabitModel


fun GetHabit.toPresentation() = HabitModel(
    id = id,
    userId = userId,
    title = title,
    description = description,
    color = color,
    frequency = frequency,
    startDate = startDate.toString(),
    startTime = startTime.toUiString(),
    isActive = isActive,
    createdAt = createdAt
)

fun List<GetHabit>.toPresentation() = map { it.toPresentation() }