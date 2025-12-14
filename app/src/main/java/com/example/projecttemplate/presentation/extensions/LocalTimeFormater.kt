package com.example.projecttemplate.presentation.extensions

import kotlinx.datetime.LocalTime


fun LocalTime.toUiString(): String {
    val hour = if (this.hour % 12 == 0) 12 else this.hour % 12
    val amPm = if (this.hour < 12) "AM" else "PM"
    return "%02d:%02d %s".format(hour, minute, amPm)
}
