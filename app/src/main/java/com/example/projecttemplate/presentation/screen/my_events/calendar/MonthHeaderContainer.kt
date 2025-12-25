package com.example.projecttemplate.presentation.screen.my_events.calendar

import android.view.View
import android.widget.TextView
import com.example.projecttemplate.R
import com.kizitonwose.calendar.view.ViewContainer

class MonthHeaderContainer(view: View) : ViewContainer(view) {
    val textView: TextView = view.findViewById(R.id.monthTitle)
}
