package com.example.composetemplate.ui.component

import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.composetemplate.ui.theme.CustomTheme

@Composable
fun HorizontalLine (
    modifier: Modifier
){
    HorizontalDivider(
        color = CustomTheme.colors.onSurface,
        thickness = 1.dp,
        modifier = modifier,
    )
}