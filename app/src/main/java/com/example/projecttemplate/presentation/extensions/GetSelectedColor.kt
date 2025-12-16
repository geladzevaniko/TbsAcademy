package com.example.projecttemplate.presentation.extensions

import android.widget.RadioButton
import android.widget.RadioGroup

fun RadioGroup.getSelectedColor(): String {
    val checkedId = this.checkedRadioButtonId
    if (checkedId == -1) return ""
    val radioButton = findViewById<RadioButton>(checkedId)
    return radioButton.tag?.toString() ?: ""
}