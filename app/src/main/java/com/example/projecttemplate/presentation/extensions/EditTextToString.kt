package com.example.projecttemplate.presentation.extensions

import android.widget.EditText


fun EditText.etToString() : String{
    return this.text.toString()
}