package com.example.homework13.extensions
import android.view.View
import com.google.android.material.snackbar.Snackbar

fun View.snackBar(
    message: String,
    duration: Int = Snackbar.LENGTH_SHORT
){
    Snackbar.make(this, message, duration).show()
}