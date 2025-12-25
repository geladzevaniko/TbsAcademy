package com.example.projecttemplate.presentation.util

import com.example.projecttemplate.presentation.model.EventDateUi
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.ZonedDateTime
import java.time.format.DateTimeFormatter
import java.time.format.TextStyle
import java.util.Locale

fun parseEventDate(isoDate: String): EventDateUi {
    val localDateTime = LocalDateTime.parse(
        isoDate,
        DateTimeFormatter.ISO_LOCAL_DATE_TIME
    )

    val year = localDateTime.year.toString()
    val month = localDateTime.month.getDisplayName(TextStyle.SHORT, Locale.ENGLISH)
    val day = localDateTime.dayOfMonth.toString()
    val time = localDateTime.format(
        DateTimeFormatter.ofPattern("hh:mm a", Locale.ENGLISH)
    )

    return EventDateUi(
        month = month,
        day = day,
        year = year,
        time = time
    )
}


fun parseServerDate(dateString: String): LocalDate {
    return LocalDateTime.parse(
        dateString,
        DateTimeFormatter.ISO_LOCAL_DATE_TIME
    ).toLocalDate()
}
