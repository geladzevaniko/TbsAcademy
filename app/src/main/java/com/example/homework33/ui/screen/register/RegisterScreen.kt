package com.example.homework33.ui.screen.register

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
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.homework33.R
import com.example.homework33.ui.component.AppButton
import com.example.homework33.ui.component.AppOutlinedTextField
import com.example.homework33.ui.navigation.Destinations.REGISTER_USERNAME
import com.example.homework33.ui.navigation.Destinations.WELCOME
import com.example.homework33.ui.theme.ComfortFontFamily

@Composable
fun RegisterScreen(
    onRegisterClick: () -> Unit,
    onBackClick: () -> Unit,
    viewModel: RegisterViewModel = viewModel()
) {
    RegisterScreenContent(
        onRegisterClick,
        onBackClick,
        viewModel
    )
}

@Composable
private fun RegisterScreenContent(
    onRegisterClick: () -> Unit,
    onBackClick: () -> Unit,
    viewModel: RegisterViewModel = viewModel()
){
    val uiState by viewModel.state.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ) {
        Spacer(Modifier.height(40.dp))

        IconButton(
            onClick = { onBackClick() },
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
            value = uiState.email,
            onValueChange = { viewModel.onEvent(RegisterEvent.OnEmailChanged(it)) },
            placeholderText = stringResource(R.string.enter_email),
        )

        Spacer(Modifier.height(16.dp))

        AppOutlinedTextField(
            value = uiState.password,
            onValueChange = { viewModel.onEvent(RegisterEvent.OnPasswordChanged(it)) },
            placeholderText = stringResource(R.string.enter_password),
            isPassword = true,
        )

        Spacer(Modifier.height(16.dp))

        AppButton(
            onClick = { onRegisterClick() },
            text = stringResource(R.string.next)
        )
    }
}

@Composable
@Preview(showBackground = true)
fun RegisterScreenPreview() {
    RegisterScreenContent(
        onRegisterClick = { },
        onBackClick = { }
    )
}

