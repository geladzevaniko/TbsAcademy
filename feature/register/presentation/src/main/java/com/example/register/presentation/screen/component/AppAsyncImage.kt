package com.example.register.presentation.screen.component

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import coil.compose.AsyncImage
import com.example.resource.R

@Composable
fun AppAsyncImage(
    imgUrl: String,
    modifier: Modifier
){
    AsyncImage(
        model = imgUrl,
        contentDescription = null,
        placeholder = painterResource(R.mipmap.ic_input),
        error = painterResource(R.mipmap.ic_input),
        modifier = modifier,
        contentScale = ContentScale.Crop
    )
}