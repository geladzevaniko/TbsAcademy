package com.example.composetemplate.ui.screen.register

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults.buttonColors
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults.cardColors
import androidx.compose.material3.CardDefaults.cardElevation
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.composetemplate.R
import com.example.composetemplate.ui.common.LocalSnackbarHostState
import com.example.composetemplate.ui.component.BottomLinedTextField
import com.example.composetemplate.ui.screen.RegisterState
import com.example.composetemplate.ui.screen.model.UiFieldModel
import com.example.composetemplate.ui.theme.TbcAppColor
import com.example.composetemplate.ui.theme.TbcAppFixedColor
import com.example.composetemplate.ui.theme.TbcAppSpacer
import com.example.composetemplate.ui.theme.TbcAppTypography
import com.example.composetemplate.ui.util.collectWithLifecycle

@Composable
fun RegisterScreen(viewModel: RegisterViewModel = hiltViewModel()) {
    val uiState by viewModel.state.collectAsStateWithLifecycle()
    val snackBarHostState = LocalSnackbarHostState.current
    val context = LocalContext.current
    
    viewModel.sideEffect.collectWithLifecycle { sideEffect ->
        when(sideEffect){
            is RegisterSideEffect.ShowSnackBar -> {
                snackBarHostState.showSnackbar(
                    context.getString(R.string.empty_field).plus(sideEffect.message)
                )
            }
        }
    }

    RegisterScreenContent(uiState, viewModel::onEvent)
}

@Composable
private fun RegisterScreenContent(
    uiState: RegisterState,
    onEvent: (RegisterEvent) -> Unit
) {

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(TbcAppColor.background)
    ) {
        TopBar()

        println(uiState.error)

        LazyColumn(
            modifier = Modifier.padding(vertical = TbcAppSpacer.spacer80)
        ) {
            items(uiState.fieldGroup) { fieldList ->
                Spacer(Modifier.height(TbcAppSpacer.spacer40))

                FieldContainer(
                    fieldList = fieldList,
                    fieldValues = uiState.fieldValues,
                    onEvent = onEvent
                )
            }
            item { Spacer(Modifier.height(TbcAppSpacer.spacer40)) }
        }

        Button(
            onClick = { onEvent(RegisterEvent.OnRegisterClick) },
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(bottom = TbcAppSpacer.spacer40)
                .safeContentPadding(),
            colors = buttonColors(
                contentColor = TbcAppFixedColor.white,
                containerColor = TbcAppFixedColor.blue
            )
        ) {
            Text(
                text = stringResource(R.string.register),
                style = TbcAppTypography.body16Normal,
                color = TbcAppFixedColor.white
            )
        }
    }
}

@Composable
private fun FieldContainer(
    fieldList: List<UiFieldModel>,
    fieldValues: Map<Int, String>,
    onEvent: (RegisterEvent) -> Unit
) {
    Card(
        modifier = Modifier
            .padding(horizontal = TbcAppSpacer.spacer40)
            .fillMaxWidth(),
        colors = cardColors(containerColor = TbcAppColor.background),
        elevation = cardElevation(defaultElevation = 5.dp)
    ) {
        fieldList.forEach { field ->

            Row {
                BottomLinedTextField(
                    value = fieldValues[field.fieldId].orEmpty(),
                    onValueChanged = {
                        onEvent(
                            RegisterEvent.OnFieldChange(
                                field.fieldId,
                                it
                            )
                        )
                    },
                    hint = field.hint,
                    keyboardType = KeyboardType.Text,
                    icon = field.icon,
                )
            }
        }

        Spacer(Modifier.height(TbcAppSpacer.spacer16))
    }
}

@Composable
private fun TopBar() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(all = TbcAppSpacer.spacer20),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = stringResource(R.string.e_auth),
            style = TbcAppTypography.title32Bold,
            color = TbcAppColor.onBackground
        )

        Text(
            text = stringResource(R.string.register),
            style = TbcAppTypography.title32Bold,
            color = TbcAppFixedColor.blue
        )
    }
}

@Composable
@Preview(showBackground = true)
private fun RegisterScreenPreview() {
    RegisterScreenContent(
        uiState = RegisterState(),
        onEvent = { },
    )
}
