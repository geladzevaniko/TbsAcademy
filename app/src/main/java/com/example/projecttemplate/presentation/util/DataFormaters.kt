package com.example.projecttemplate.presentation.util

import com.example.projecttemplate.presentation.model.EventDateUi
import java.time.LocalDate
import java.time.ZonedDateTime
import java.time.format.DateTimeFormatter
import java.time.format.TextStyle
import java.util.Locale

fun parseEventDate(isoDate: String): EventDateUi {
    val zonedDateTime = ZonedDateTime.parse(isoDate)

    val year = zonedDateTime.year.toString()
    val month = zonedDateTime.month.getDisplayName(TextStyle.SHORT, Locale.ENGLISH)
    val day = zonedDateTime.dayOfMonth.toString()
    val time = zonedDateTime.format(DateTimeFormatter.ofPattern("hh:mm a", Locale.ENGLISH))

    return EventDateUi(month = month, day = day, year = year, time = time)
}

fun parseServerDate(dateString: String): LocalDate {
    return ZonedDateTime.parse(dateString).toLocalDate()
}