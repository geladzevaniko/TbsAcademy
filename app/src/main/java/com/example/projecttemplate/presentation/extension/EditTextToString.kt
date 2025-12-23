package com.example.projecttemplate.presentation.extension

import android.widget.EditText


fun EditText.etToString() : String{
    return this.text.toString()
}