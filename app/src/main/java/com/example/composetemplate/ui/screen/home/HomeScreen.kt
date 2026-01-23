package com.example.composetemplate.ui.screen.home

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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults.buttonColors
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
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
import com.example.composetemplate.ui.screen.common.model.OrderModel
import com.example.composetemplate.ui.screen.common.model.OrderStatusEnum
import com.example.composetemplate.ui.theme.Black
import com.example.composetemplate.ui.theme.Gray
import com.example.composetemplate.ui.theme.Green
import com.example.composetemplate.ui.theme.LightBlack
import com.example.composetemplate.ui.theme.Orange
import com.example.composetemplate.ui.theme.Radius
import com.example.composetemplate.ui.theme.Red
import com.example.composetemplate.ui.theme.Spacer
import com.example.composetemplate.ui.theme.Transparent
import com.example.composetemplate.ui.theme.White

@Composable
fun HomeScreen(
    routeDetail: (Int) -> Unit,
    viewModel: HomeViewModel = hiltViewModel()
){
    val uiState by viewModel.state.collectAsStateWithLifecycle()
    val onEvent = viewModel::onEvent

    LaunchedEffect(Unit) {
        onEvent(HomeEvent.FetchOrders)
    }

    HomeScreenContent(
        uiState = uiState,
        routeDetail= routeDetail,
        onEvent = onEvent
    )
}

@Composable
private fun HomeScreenContent(
    uiState: HomeState,
    routeDetail: (Int) -> Unit,
    onEvent: (HomeEvent) -> Unit
){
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

        Spacer(Modifier.height(Spacer.spacer32))

        LazyRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            items(
                items = uiState.orderStatusList
            ){ status ->
                StatusButton(
                    orderStatus = status,
                    selected = status == uiState.selectedStatus,
                    onClick = {
                        onEvent(HomeEvent.FilterOrders(orderList = uiState.orderList, orderStatus = status))
                        onEvent(HomeEvent.StatusSelect(status))
                    },
                )
            }
        }

        Spacer(Modifier.height(Spacer.spacer32))

        LazyColumn {
            items(
                items = uiState.filteredOrderList,
                key = {it.id}
            ){ order ->
                OrderItem(
                    orderItem = order,
                    routeDetail = { routeDetail(order.id) }
                )
            }
        }
    }
}

@Composable
private fun TopAppBar(){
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
            text = stringResource(R.string.my_orders),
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
private fun StatusButton(
    orderStatus: OrderStatusEnum,
    selected: Boolean,
    onClick: () -> Unit
){
    Button(
        onClick = { onClick() },
        modifier = Modifier.height(31.dp),
        colors = buttonColors(
            containerColor = if (selected) LightBlack else Transparent,
            contentColor = if (selected) White else Black
        )
    ) {
        Text(
            text = orderStatus.toString(),
            style = MaterialTheme.typography.labelMedium
        )
    }
}

@Composable
private fun OrderItem(
    orderItem : OrderModel,
    routeDetail: () -> Unit,
    )  = with(orderItem) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(18.dp)
    ) {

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

        Row (
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ){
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
            Text(
                text = status.toString(),
                color = when (status) {
                    OrderStatusEnum.PENDING -> Orange
                    OrderStatusEnum.DELIVERED -> Green
                    OrderStatusEnum.CANCELED -> Red
                }
            )

            Button(
                onClick = { routeDetail() },
                modifier = Modifier.height(35.dp),
                shape = Radius.radius17,
                border = BorderStroke(1.dp, Black),
                colors = buttonColors(
                    contentColor = Black,
                    containerColor = Transparent
                )
            ) {
                Text(stringResource(R.string.details))
            }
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
private fun HomeScreenPreview(){
    HomeScreenContent(
        uiState = HomeState(),
        routeDetail = {},
        onEvent = {}
    )
}
