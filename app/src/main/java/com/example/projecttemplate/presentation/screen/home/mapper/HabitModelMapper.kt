package com.example.projecttemplate.presentation.screen.home.mapper

import com.example.projecttemplate.domain.model.habit.GetHabit
import com.example.projecttemplate.presentation.extensions.toLocalTime
import com.example.projecttemplate.presentation.screen.home.model.HabitModel
import kotlinx.datetime.LocalDate

fun HabitModel.toDomain(): GetHabit {
    return GetHabit(
        id = id,
        userId = userId,
        title = title,
        description = description,
        color = color,
        frequency = frequency,
        startDate = LocalDate.parse(startDate),
        startTime = startTime.toLocalTime(),
        isActive = isActive,
        createdAt = createdAt
    )
}