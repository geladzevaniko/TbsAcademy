package com.example.homework33.ui.screen.register_username

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.homework33.ui.navigation.Destinations.REGISTER
import com.example.homework33.ui.navigation.Destinations.WELCOME
import com.example.homework33.R
import com.example.homework33.ui.component.AppButton
import com.example.homework33.ui.component.AppOutlinedTextField
import com.example.homework33.ui.theme.ComfortFontFamily
import com.example.homework33.ui.theme.RobotoFontFamily

@Composable
fun RegisterUserNameScreen(navController: NavHostController) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ) {
        var text by remember { mutableStateOf("") }

        Spacer(Modifier.height(40.dp))

        IconButton(
            onClick = { navController.navigate(REGISTER) },
            modifier = Modifier.size(15.dp)
        ) {
            Icon(
                painter = painterResource(R.drawable.ic_back_arrow),
                contentDescription = null,
                modifier = Modifier.size(15.dp),
            )
        }

        Spacer(Modifier.height(32.dp))

        Text(
            text = stringResource(R.string.register),
            fontSize = 36.sp,
            fontFamily = ComfortFontFamily,
            fontWeight = FontWeight.Normal
        )

        Spacer(Modifier.height(32.dp))

        AppOutlinedTextField(
            value = text,
            onValueChange = { text = it },
            placeholderText = stringResource(R.string.enter_username),
        )

        Spacer(Modifier.height(16.dp))

        AppButton(
            onClick = { navController.navigate(WELCOME) },
            text = stringResource(R.string.signup)
        )

        Spacer(Modifier.height(32.dp))

        Text(
            text = buildAnnotatedString {
                append(stringResource(R.string.policy).plus(" "))

                pushStyle(SpanStyle(textDecoration = TextDecoration.Underline))
                append(stringResource(R.string.trems_service).plus(" "))
                pop()

                append(stringResource(R.string.and).plus(" "))

                pushStyle(SpanStyle(textDecoration = TextDecoration.Underline))
                append(stringResource(R.string.privacy_policy).plus(" "))
                pop()
            },
            fontFamily = RobotoFontFamily,
            fontWeight = FontWeight.Normal
        )
    }
}

@Composable
@Preview(showBackground = true)
fun RegisterUserNameScreenPreview() {
    val navController = rememberNavController()
    RegisterUserNameScreen(navController)
}

