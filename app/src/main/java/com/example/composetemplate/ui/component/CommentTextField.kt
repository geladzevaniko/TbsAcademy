package com.example.composetemplate.ui.component

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import com.example.composetemplate.R
import com.example.composetemplate.ui.theme.AppFixedColors
import com.example.composetemplate.ui.theme.AppRadius
import com.example.composetemplate.ui.theme.CustomTheme

@Composable
fun CommentTextField(
    value: String,
    onValueChange: () -> Unit
) {
    TextField(
        value = value,
        onValueChange = { onValueChange() },
        modifier = Modifier
            .fillMaxWidth()
            .wrapContentHeight()
            .clip(AppRadius.radius25),
        trailingIcon = {
            Icon(
                painter = painterResource(R.drawable.ic_file),
                contentDescription = null,
                tint = CustomTheme.colors.onSurfaceSecondary
            )
        },
        colors = TextFieldDefaults.colors(
            focusedContainerColor = CustomTheme.colors.onBackground,
            unfocusedContainerColor = CustomTheme.colors.onBackground,
            disabledContainerColor = CustomTheme.colors.onBackground,

            focusedTextColor =  CustomTheme.colors.onSurfaceSecondary,
            unfocusedTextColor =  CustomTheme.colors.onSurfaceSecondary,

            focusedIndicatorColor = AppFixedColors.Transparent,
            unfocusedIndicatorColor = AppFixedColors.Transparent
        ),
        placeholder = {
            Text(
                text = stringResource(R.string.write_comment),
                style = CustomTheme.typography.labelSmall,
                color = CustomTheme.colors.onSurfaceSecondary
            )
        }
    )
}