package com.example.projecttemplate.presentation.extensions

import android.view.View
import com.google.android.material.snackbar.Snackbar


fun View.snackBar(message: String, duration: Int = Snackbar.LENGTH_SHORT){
    Snackbar.make(this, message, duration).show()
}

fun View.handleButton(visibility: Boolean){
    isEnabled = !visibility
    alpha = if (isEnabled)  1f else  0.5f
}

fun View.hide(){
    visibility = View.GONE
}

fun View.show(){
    visibility = View.VISIBLE
}