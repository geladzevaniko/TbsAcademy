package com.example.composetemplate.ui.compoent

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import coil.compose.AsyncImage
import com.example.composetemplate.R
import com.example.composetemplate.ui.theme.AppRad

@Composable
fun AppAsyncImage(
    imgUrl: String,
){
    AsyncImage(
        model = imgUrl,
        contentDescription = null,
        placeholder = painterResource(R.mipmap.default_picture),
        error = painterResource(R.mipmap.default_picture),
        modifier = Modifier
            .clip(AppRad.radius25)
            .fillMaxWidth(),
        contentScale = ContentScale.Crop
    )
}