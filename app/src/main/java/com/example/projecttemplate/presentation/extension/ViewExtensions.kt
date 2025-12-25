package com.example.projecttemplate.presentation.extension

import android.view.View
import com.google.android.material.snackbar.Snackbar
import androidx.core.view.isVisible
import androidx.interpolator.view.animation.FastOutSlowInInterpolator

fun View.snackBar(message: String, duration: Int = Snackbar.LENGTH_SHORT){
    Snackbar.make(this, message, duration).show()
}

fun View.show(){
    this.isVisible = true
}

fun View.hide(){
    this.isVisible = false
}

fun View.showSmooth(
    duration: Long = 250
) {
    if (isVisible) return

    alpha = 0f
    translationY = height.toFloat()
    isVisible = true

    animate()
        .alpha(1f)
        .translationY(0f)
        .setDuration(duration)
        .setInterpolator(FastOutSlowInInterpolator())
        .start()
}

fun View.hideSmooth(
    duration: Long = 200
) {
    if (!isVisible) return

    animate()
        .alpha(0f)
        .translationY(height.toFloat())
        .setDuration(duration)
        .setInterpolator(FastOutSlowInInterpolator())
        .withEndAction {
            isVisible = false
        }
        .start()
}
