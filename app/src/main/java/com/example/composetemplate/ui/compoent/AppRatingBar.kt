package com.example.composetemplate.ui.compoent

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.composetemplate.ui.theme.CustomTheme


@Composable
fun AppRatingBar(
    rating: Int,
    maxStars : Int = 5,
    filledColor: Color = CustomTheme.colors.white,
    unfilledColor: Color = CustomTheme.colors.gray
){
    Row {
        repeat(maxStars) { index ->
            Icon(
                imageVector = Icons.Filled.Star,
                contentDescription = null,
                tint = if (index < rating) filledColor else unfilledColor,
                modifier = Modifier.size(14.dp)
            )
        }
    }
}