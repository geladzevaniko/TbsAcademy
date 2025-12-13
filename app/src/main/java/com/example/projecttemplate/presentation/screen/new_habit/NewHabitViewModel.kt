package com.example.projecttemplate.presentation.screen.new_habit

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import java.time.LocalDate
import java.time.LocalTime

class NewHabitViewModel : ViewModel(){
    private val _startDate = MutableStateFlow<LocalDate?>(null)
    val startDate: StateFlow<LocalDate?> = _startDate

    private val _startTime = MutableStateFlow<LocalTime?>(null)
    val startTime: StateFlow<LocalTime?> = _startTime

    fun onStartDateSelected(date: LocalDate) {
        _startDate.value = date
    }

    fun onStartTimeSelected(time: LocalTime) {
        _startTime.value = time
    }
}