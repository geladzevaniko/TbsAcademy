package com.example.homework33.ui.screen.welcome

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults.buttonColors
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.homework33.R
import com.example.homework33.ui.theme.Black
import com.example.homework33.ui.theme.RobotoFontFamily
import com.example.homework33.ui.theme.White


@Composable
fun WelcomeScreen(
    onLoginClick: () -> Unit,
    onRegisterClick: () -> Unit
){
    WelcomeScreenContent(
        onLoginClick = onLoginClick,
        onRegisterClick = onRegisterClick
    )
}

@Composable
private fun WelcomeScreenContent(
    onLoginClick: () -> Unit,
    onRegisterClick: () -> Unit
) {
    Box(
        modifier = Modifier.fillMaxSize(),
    ) {

        Image(
            painter = painterResource(R.mipmap.background_img),
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize(),
            contentDescription = null
        )

        Image(
            modifier = Modifier.align(Alignment.Center),
            painter = painterResource(R.drawable.ic_applogo),
            contentDescription = stringResource(R.string.app_logo),
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomStart)
                .background(White)
                .padding(
                    horizontal = 16.dp,
                    vertical = 33.dp
                ),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Button(
                onClick = { onLoginClick() },
                modifier = Modifier
                    .width(167.dp)
                    .height(52.dp),
                colors = buttonColors(
                    contentColor = Black,
                    containerColor = White,
                ),
                shape = RoundedCornerShape(6.dp),
                border = BorderStroke(2.dp, Black),
            ) {
                Text(
                    text = stringResource(R.string.log_in).uppercase(),
                    fontSize = 13.sp,
                    fontFamily = RobotoFontFamily,
                    fontWeight = FontWeight.Bold
                )
            }

            Button(
                onClick = { onRegisterClick() },
                modifier = Modifier
                    .width(167.dp)
                    .height(52.dp),
                colors = buttonColors(
                    contentColor = White,
                    containerColor = Black,
                ),
                shape = RoundedCornerShape(6.dp),
                border = BorderStroke(2.dp, Black),
            ) {
                Text(
                    text = stringResource(R.string.register).uppercase(),
                    fontSize = 13.sp,
                    fontFamily = RobotoFontFamily,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
@Preview(showBackground = true)
fun WelcomeScreenPreview() {
    WelcomeScreenContent(
        onLoginClick = { },
        onRegisterClick = {  }
    )
}