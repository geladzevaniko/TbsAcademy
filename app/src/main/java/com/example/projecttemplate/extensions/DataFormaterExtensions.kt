package com.example.projecttemplate.extensions

import java.time.LocalDate
import java.time.LocalDateTime
import java.time.ZoneId
import java.time.format.DateTimeFormatter

fun LocalDateTime.toFormattedDate(): String{
    val today = LocalDate.now(ZoneId.systemDefault())
    val messageDate = this.toLocalDate()
    val dateFormatter = DateTimeFormatter.ofPattern("h:mm a")

    return when {
        messageDate.isEqual(today) ->
            "Today, ${this.format(dateFormatter)}"
        messageDate.isEqual(today.minusDays(1)) ->
            "Yesterday, ${this.format(dateFormatter)}"
        else ->
            this.format(DateTimeFormatter.ofPattern("MMM d, h:mm a"))
    }
}