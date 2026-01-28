package com.example.composetemplate.ui.compoent

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.example.composetemplate.ui.theme.CustomTheme

@Composable
fun AppWhiteText(
    text: String
) {
    
    Text(
        text = text,
        style = CustomTheme.typography.labelMedium,
        color = CustomTheme.colors.white
    )
}