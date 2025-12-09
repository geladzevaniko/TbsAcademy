package com.example.projecttemplate.presentation.extensions

import android.widget.ImageView
import coil.load
import coil.request.CachePolicy
import coil.size.Scale


fun ImageView.loadImage(
    url: String?,
    placeholder: Int,
    error: Int,
) {
    this.load(url) {
        crossfade(true)
        placeholder(placeholder)
        error(error)
        scale(Scale.FILL)
        memoryCachePolicy(CachePolicy.ENABLED)
        diskCachePolicy(CachePolicy.ENABLED)
    }
}