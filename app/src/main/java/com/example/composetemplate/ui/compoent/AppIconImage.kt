package com.example.composetemplate.ui.compoent

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import com.example.composetemplate.ui.theme.AppSpacer

@Composable
fun AppIconImage (
    painter: Int
) {
    Image(
        painter = painterResource(painter),
        contentDescription = null,
        modifier = Modifier.padding(end = AppSpacer.spacer9)
    )
}