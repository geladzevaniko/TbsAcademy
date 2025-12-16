package com.example.projecttemplate.presentation.screen.new_habit.mapper

import com.example.projecttemplate.domain.model.habit.AddHabit
import com.example.projecttemplate.presentation.screen.new_habit.model.AddHabitModel


fun AddHabitModel.toDomain() = AddHabit(
    id = id,
    userId = userId,
    title = title,
    description = description,
    color = color,
    frequency = frequency,
    startDate = startDate.toString(),
    startTime = startTime.toString(),
    isActive = isActive,
    createdAt = createdAt
)