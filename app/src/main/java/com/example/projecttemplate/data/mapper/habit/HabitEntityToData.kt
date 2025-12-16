package com.example.projecttemplate.data.mapper.habit

import com.example.projecttemplate.data.local.room.model.habit.HabitEntity
import com.example.projecttemplate.data.remote.model.habit.AddHabitDto
import com.example.projecttemplate.domain.model.habit.GetHabit
import kotlinx.datetime.LocalDate
import kotlinx.datetime.LocalTime

fun HabitEntity.toData() = AddHabitDto(
    id = id,
    title = title,
    userId = userId,
    description = description,
    color = color,
    frequency = frequency,
    startDate = LocalDate.parse(startDate).toString(),
    startTime = LocalTime.parse(startTime).toString(),
    isActive = isActive,
    createdAt = createdAt
)
