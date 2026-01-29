package com.example.composetemplate.ui.component

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import coil.compose.AsyncImage
import com.example.composetemplate.R

@Composable
fun AppAsyncImage(
    imgUrl: String,
    modifier: Modifier
){
    AsyncImage(
        model = imgUrl,
        contentDescription = null,
        placeholder = painterResource(R.mipmap.default_picture),
        error = painterResource(R.mipmap.default_picture),
        modifier = modifier,
        contentScale = ContentScale.Crop
    )
}