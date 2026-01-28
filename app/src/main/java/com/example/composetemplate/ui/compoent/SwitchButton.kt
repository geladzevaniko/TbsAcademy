package com.example.composetemplate.ui.compoent

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.composetemplate.R
import com.example.composetemplate.ui.theme.AppSpacer
import com.example.composetemplate.ui.theme.CustomTheme


@Composable
fun SwitchButton(
    isDark: Boolean,
    onToggle: (Boolean) -> Unit
) {
    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = if (isDark)
                stringResource(R.string.dark)
            else
                stringResource(R.string.light),
            color = if (isDark)
                CustomTheme.colors.white
            else
                CustomTheme.colors.gray
        )


        Spacer(Modifier.width(AppSpacer.spacer9))


        Switch(
            checked = isDark,
            onCheckedChange = onToggle
        )
    }
}