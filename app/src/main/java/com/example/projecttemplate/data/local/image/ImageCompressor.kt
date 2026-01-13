package com.example.projecttemplate.data.local.image

import android.content.Context
import android.graphics.Bitmap
import android.graphics.ImageDecoder
import android.os.Build
import android.provider.MediaStore
import dagger.hilt.android.qualifiers.ApplicationContext
import java.io.ByteArrayOutputStream
import javax.inject.Inject
import androidx.core.net.toUri

@Suppress("DEPRECATION")
class ImageCompressor @Inject constructor(
    @ApplicationContext private val context: Context
){
    fun compress(uri: String, quality: Int): ByteArray{
        val imageUri = uri.toUri()

        val bitmap = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            val source = ImageDecoder.createSource(
                context.contentResolver,
                imageUri
            )
            ImageDecoder.decodeBitmap(source)
        } else {
            MediaStore.Images.Media.getBitmap(
                context.contentResolver,
                imageUri
            )
        }

        val outputStream = ByteArrayOutputStream()
        bitmap.compress(
            Bitmap.CompressFormat.JPEG,
            quality,
            outputStream
        )

        return outputStream.toByteArray()
    }
}
