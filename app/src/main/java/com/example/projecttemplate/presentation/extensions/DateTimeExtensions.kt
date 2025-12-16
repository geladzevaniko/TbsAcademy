package com.example.projecttemplate.presentation.extensions

import kotlinx.datetime.Clock
import kotlinx.datetime.LocalDate
import kotlinx.datetime.LocalTime
import kotlinx.datetime.TimeZone
import kotlinx.datetime.todayIn
import kotlinx.datetime.toLocalDateTime


fun Clock.System.currentLocalDate(): LocalDate {
    return this.todayIn(TimeZone.currentSystemDefault())
}


fun Clock.System.currentLocalTime(): LocalTime {
    return this.now()
        .toLocalDateTime(TimeZone.currentSystemDefault())
        .time
}

fun Clock.System.currentLocalDateTime(): kotlinx.datetime.LocalDateTime {
    return this.now()
        .toLocalDateTime(TimeZone.currentSystemDefault())
}