package com.example.projecttemplate.presentation.extensions

import kotlinx.datetime.LocalTime

import java.time.format.DateTimeFormatter
import java.util.Locale
import kotlinx.datetime.toKotlinLocalTime


fun LocalTime.toUiString(): String {
    val hour = if (this.hour % 12 == 0) 12 else this.hour % 12
    val amPm = if (this.hour < 12) "AM" else "PM"
    return "%02d:%02d %s".format(hour, minute, amPm)
}

private val amPmFormatter = DateTimeFormatter.ofPattern("hh:mm a", Locale.ENGLISH)

fun String.toLocalTime(): LocalTime {
    return try {
        LocalTime.parse(this)
    } catch (e: Exception) {
        java.time.LocalTime.parse(this, amPmFormatter).toKotlinLocalTime()
    }
}