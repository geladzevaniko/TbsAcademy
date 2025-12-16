package com.example.projecttemplate.presentation.extensions

import androidx.appcompat.widget.AppCompatButton
import androidx.core.content.ContextCompat
import com.example.projecttemplate.R


fun AppCompatButton.activeButton() {
    this.setBackgroundResource(R.drawable.active_button)
    this.setTextColor(ContextCompat.getColor(this.context, R.color.white))
}

fun AppCompatButton.inactiveButton() {
    this.setBackgroundResource(R.drawable.inactive_button)
    this.setTextColor(ContextCompat.getColor(this.context, R.color.black))
}
