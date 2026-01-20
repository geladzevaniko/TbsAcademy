package com.example.homework33.ui.screen.login

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.homework33.R
import com.example.homework33.ui.component.AppButton
import com.example.homework33.ui.component.AppOutlinedTextField
import com.example.homework33.ui.theme.ComfortFontFamily

@Composable
fun LoginScreen(
    onLoginClick: () -> Unit,
    onBackClick: () -> Unit,
    viewModel: LoginViewModel = hiltViewModel()
) {
    val uiState by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.sideEffect.collect { sideEffect ->
            when(sideEffect){
                LoginSideEffect.NavigationToHome -> onLoginClick()
            }
        }
    }

    LoginScreenContent(
        uiState = uiState,
        onBackClick,
        viewModel
    )
}

@Composable
private fun LoginScreenContent(
    uiState: LoginState,
    onBackClick: () -> Unit,
    viewModel: LoginViewModel = viewModel()
){

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ) {
        if (uiState.loader){
            Loader()
        }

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
            text = stringResource(R.string.log_in),
            fontSize = 36.sp,
            fontFamily = ComfortFontFamily,
            fontWeight = FontWeight.Normal
        )

        Spacer(Modifier.height(32.dp))

        AppOutlinedTextField(
            value = uiState.email.trim(),
            onValueChange = { viewModel.onEvent(LoginEvent.OnEmailChanged(it))},
            placeholderText = stringResource(R.string.enter_email),
        )

        Spacer(Modifier.height(16.dp))

        AppOutlinedTextField(
            value = uiState.password.trim(),
            onValueChange = { viewModel.onEvent(LoginEvent.OnPasswordChanged(it)) },
            placeholderText = stringResource(R.string.enter_password),
            isPassword = true,
        )

        Spacer(Modifier.height(16.dp))

        AppButton(
            onClick = {
                viewModel.onEvent(
                    LoginEvent.Login(
                        uiState.email,
                        uiState.password
                    )
                )
            },
            text = stringResource(R.string.log_in)
        )
    }
}

@Composable
private fun Loader(){
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator()
    }
}

@Composable
@Preview(showBackground = true)
fun LoginScreenPreview() {
    LoginScreenContent(
        uiState = LoginState(),
        onBackClick = { },
    )
}

