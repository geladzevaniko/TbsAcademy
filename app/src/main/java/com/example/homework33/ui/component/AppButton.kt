package com.example.homework33.ui.component

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults.buttonColors
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.homework33.ui.theme.Black

@Composable
fun AppButton(
    onClick: () -> Unit,
    text: String
){
    Button(
        onClick = { onClick() },
        shape = RoundedCornerShape(6.dp),
        colors = buttonColors(containerColor = Black),
        modifier = Modifier
            .fillMaxWidth()
            .height(52.dp)
    ) {
        Text(text = text.uppercase())
    }
}