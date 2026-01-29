package com.example.composetemplate.ui.util

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

fun formatTimestamp(timestamp: Long): String {
    val date = Date(timestamp)
    val formatter = SimpleDateFormat("d MMMM 'at' h:mm a", Locale.ENGLISH)
    return formatter.format(date)
}