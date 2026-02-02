package com.example.composetemplate.ui.component

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.composetemplate.ui.theme.TbcAppColor
import com.example.composetemplate.ui.theme.TbcAppFixedColor
import com.example.composetemplate.ui.theme.TbcAppSpacer
import com.example.composetemplate.ui.theme.TbcAppTypography
import com.example.composetemplate.ui.theme.tbsAppFixedColors

@Composable
fun BottomLinedTextField(
    value: String,
    onValueChanged: (String) -> Unit,
    hint: String,
    keyboardType: KeyboardType,
    icon: String?
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.padding(end = TbcAppSpacer.spacer20),
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextField(
                value = value,
                onValueChange = onValueChanged,
                placeholder = {
                    Text(
                        text = hint,
                        style = TbcAppTypography.body16Normal,
                        color = TbcAppColor.onSurface
                    )
                },
                modifier = Modifier.weight(1f),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = TbcAppFixedColor.transparent,
                    unfocusedContainerColor = TbcAppFixedColor.transparent,
                    focusedIndicatorColor = TbcAppFixedColor.transparent,
                    unfocusedIndicatorColor = TbcAppFixedColor.transparent,
                    disabledIndicatorColor = TbcAppFixedColor.transparent,
                    focusedTextColor = TbcAppColor.onSurface,
                    unfocusedTextColor = TbcAppColor.onSurface
                ),
                singleLine = true,
                keyboardOptions = KeyboardOptions(
                    keyboardType = keyboardType
                )
            )

            AppAsyncImage(
                imgUrl = icon.orEmpty(),
                modifier = Modifier.size(28.dp),
            )
        }
        HorizontalDivider(
            modifier = Modifier.padding(horizontal = TbcAppSpacer.spacer16),
            color = TbcAppColor.onSurface,
            thickness = 1.dp
        )
    }
}