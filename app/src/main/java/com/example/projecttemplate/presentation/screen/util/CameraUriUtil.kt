package com.example.projecttemplate.presentation.screen.util

import android.content.Context
import android.net.Uri
import androidx.core.content.FileProvider
import java.io.File

fun createCameraPictureUri(context: Context): Uri {
    val imageFile = File.createTempFile(
        "camera_",
        ".jpg",
        context.cacheDir
    )

    return FileProvider.getUriForFile(
        context,
        "${context.packageName}.fileprovider",
        imageFile
    )
}