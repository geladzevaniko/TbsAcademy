package com.example.composetemplate.ui.screen.detail

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults.buttonColors
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.composetemplate.R
import com.example.composetemplate.ui.screen.common.model.OrderStatusEnum
import com.example.composetemplate.ui.theme.Black
import com.example.composetemplate.ui.theme.Gray
import com.example.composetemplate.ui.theme.Green
import com.example.composetemplate.ui.theme.Orange
import com.example.composetemplate.ui.theme.Radius
import com.example.composetemplate.ui.theme.Red
import com.example.composetemplate.ui.theme.Spacer
import com.example.composetemplate.ui.theme.Transparent


@Composable
fun DetailScreen(
    routeHome: () -> Unit,
    orderId: Int,
    viewModel: DetailViewModel = hiltViewModel()
) {
    val uiState by viewModel.state.collectAsStateWithLifecycle()
    val onEvent = viewModel::onEvent

    DetailScreenContent(
        routeHome = routeHome,
        uiState = uiState,
        orderId = orderId,
        onEvent = onEvent
    )

    LaunchedEffect(Unit) {
        onEvent(DetailEvent.FetchOrderById(orderId))
        viewModel.sideEffect.collect { sideEffect ->
            when(sideEffect){
                DetailSideEffect.NavigateToHome -> routeHome()
            }
        }
    }
}

@Composable
private fun DetailScreenContent(
    routeHome: () -> Unit,
    uiState: DetailState,
    orderId: Int,
    onEvent: (DetailEvent) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = Spacer.spacer20)
    ) {
        if (uiState.isLoading){
            Loader()
        }

        Spacer(Modifier.height(Spacer.spacer28))

        TopAppBar()

        Spacer(Modifier.height(Spacer.spacer28))

        OrderItem(
            routeHome = routeHome,
            uiState = uiState,
            orderId = orderId,
            onEvent = onEvent
        )

    }
}

@Composable
private fun TopAppBar() {
    Row(
        modifier = Modifier
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(
            onClick = { }
        ) {
            Image(
                painter = painterResource(R.drawable.ic_humburgermenu),
                contentDescription = null
            )
        }

        Text(
            text = stringResource(R.string.order_details),
            style = MaterialTheme.typography.titleLarge,
            color = Black,
        )

        IconButton(
            onClick = {}
        ) {
            Image(
                painter = painterResource(R.drawable.ic_notification),
                contentDescription = null
            )
        }
    }

}

@Composable
private fun OrderItem(
    routeHome: () -> Unit,
    uiState: DetailState,
    orderId: Int,
    onEvent: (DetailEvent) -> Unit
) {
    uiState.order?.let {
        with(uiState.order) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(18.dp)
            ) {
                var expanded by remember { mutableStateOf(false) }

                Spacer(modifier = Modifier.height(Spacer.spacer18))
                Spacer(modifier = Modifier.width(Spacer.spacer18))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row {
                        Text(
                            text = stringResource(R.string.order),
                            style = MaterialTheme.typography.titleLarge
                        )

                        Text(
                            modifier = Modifier.padding(start = Spacer.spacer5),
                            text = orderNumber,
                            style = MaterialTheme.typography.titleLarge
                        )
                    }

                    Text(
                        text = data,
                        style = MaterialTheme.typography.labelMedium,
                        color = Gray
                    )

                }

                Spacer(modifier = Modifier.height(Spacer.spacer24))

                Row {
                    Text(
                        text = stringResource(R.string.tracking_number),
                        style = MaterialTheme.typography.labelMedium,
                        color = Gray
                    )

                    Text(
                        text = trackingNumber,
                        style = MaterialTheme.typography.labelMedium,
                        color = Black
                    )
                }

                Spacer(modifier = Modifier.height(Spacer.spacer24))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row {
                        Text(
                            text = stringResource(R.string.quantity),
                            style = MaterialTheme.typography.labelMedium,
                            color = Gray
                        )

                        Text(
                            text = quantity,
                            style = MaterialTheme.typography.labelMedium,
                            color = Black
                        )
                    }

                    Row {
                        Text(
                            text = stringResource(R.string.subtotal),
                            style = MaterialTheme.typography.labelMedium,
                            color = Gray
                        )

                        Text(
                            text = subtotal,
                            style = MaterialTheme.typography.labelMedium,
                            color = Black
                        )
                    }
                }

                Spacer(modifier = Modifier.height(Spacer.spacer24))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row {
                        Box {
                            Button(
                                onClick = { expanded = true },
                                colors = buttonColors(containerColor = Transparent)
                            ) {
                                Text(
                                    text = uiState.selectedStatus.toString(),
                                    color = when (uiState.selectedStatus.toString()) {
                                        OrderStatusEnum.PENDING.toString() -> Orange
                                        OrderStatusEnum.DELIVERED.toString() -> Green
                                        else -> Red
                                    }
                                )
                            }

                            DropdownMenu(
                                expanded = expanded,
                                onDismissRequest = { expanded = false }
                            ) {
                                uiState.orderStatusList.forEach { item ->
                                    DropdownMenuItem(
                                        text = {
                                            Text(
                                                text = item.toString(),
                                                color = when (item) {
                                                    OrderStatusEnum.PENDING -> Orange
                                                    OrderStatusEnum.DELIVERED -> Green
                                                    OrderStatusEnum.CANCELED -> Red
                                                }
                                            )
                                        },
                                        onClick = {
                                            onEvent(DetailEvent.SelectStatus(item))
                                            expanded = false
                                        }
                                    )
                                }
                            }
                        }
                    }
                }

                Spacer(Modifier.height(Spacer.spacer18))

                Button(
                    onClick = {
                        onEvent(DetailEvent.UpdateOrderStatus(orderId, uiState.selectedStatus))
                    },
                    modifier = Modifier
                        .height(35.dp)
                        .fillMaxWidth(),
                    shape = Radius.radius17,
                    border = BorderStroke(1.dp, Black),
                    colors = buttonColors(
                        contentColor = Black,
                        containerColor = Transparent
                    )
                ) {
                    Text(stringResource(R.string.save_changes))
                }

                Spacer(Modifier.height(Spacer.spacer18))
            }
            Spacer(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp)
                    .background(
                        brush = Brush.verticalGradient(
                            colors = listOf(
                                Color.Black.copy(alpha = 0.2f),
                                Color.Transparent
                            )
                        )
                    )
            )
        }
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
private fun DetailScreenPreview() {
    DetailScreenContent(
        routeHome = {},
        uiState = DetailState(),
        orderId = 0,
        onEvent = {}
    )
}