package com.example.projecttemplate.presentation.screen.home.model



data class HabitModel (
    val id: String,
    val userId: String,
    val title: String,
    val description: String? = null,
    val color: String,
    val frequency: String,
    val startDate: String,
    val startTime: String,
    val isActive: Boolean,
    val createdAt: String?
)