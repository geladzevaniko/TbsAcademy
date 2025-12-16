package com.example.projecttemplate.data.mapper.habit

import com.example.projecttemplate.data.local.room.model.habit.HabitEntity
import com.example.projecttemplate.domain.model.habit.GetHabit
import kotlinx.datetime.LocalDate
import kotlinx.datetime.LocalTime

fun HabitEntity.toDomain() = GetHabit(
    id = id,
    userId = userId,
    title = title,
    description = description,
    color = color,
    frequency = frequency,
    startDate = LocalDate.parse(startDate),
    startTime = LocalTime.parse(startTime),
    isActive = isActive,
    createdAt = createdAt
)
