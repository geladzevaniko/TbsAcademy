package com.example.projecttemplate.presentation.extensions

import android.content.Context
import androidx.appcompat.app.AlertDialog

fun Context.showBlockingDialog(
    title: String,
    message: String,
    positiveText: String,
    negativeText: String,
    onPositive: () -> Unit,
    onNegative: () -> Unit
) {
    AlertDialog.Builder(this)
        .setTitle(title)
        .setMessage(message)
        .setCancelable(false)
        .setPositiveButton(positiveText) { _, _ ->
            onPositive()
        }
        .setNegativeButton(negativeText) { _, _ ->
            onNegative()
        }
        .show()
}