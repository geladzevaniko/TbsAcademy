package com.example.projecttemplate.presentation.screen.new_habit.model

import kotlinx.datetime.LocalDate
import kotlinx.datetime.LocalTime


data class AddHabitModel (
    val id : String,
    val userId: String,
    val title: String,
    val description: String? = null,
    val color: String,
    val frequency: String,
    val startDate: LocalDate,
    val startTime: LocalTime,
    val isActive: Boolean,
    val createdAt: String?
)