package com.example.composetemplate.ui.screen

import com.example.composetemplate.domain.usecase.order.FetchOrderUseCase
import com.example.composetemplate.ui.common.BaseViewModel
import com.example.composetemplate.ui.screen.mapper.order.toPresentation
import com.example.composetemplate.ui.screen.model.OrderModel
import com.example.composetemplate.ui.screen.model.OrderStatusEnum
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val fetchOrderUseCase: FetchOrderUseCase
): BaseViewModel<HomeState, HomeEvent, Unit>(HomeState()){

    override fun onEvent(event: HomeEvent) {
        when(event){
            is HomeEvent.FilterOrders -> filterOrders(event.orderList, event.orderStatus)
            is HomeEvent.StatusSelect -> updateState { copy(selectedStatus = event.selectedStatus) }
        }
    }

    init {
        fetchOrder()
    }

    private fun fetchOrder(){
        handleResponse(
            apiCall = { fetchOrderUseCase() },
            onSuccess = {
                updateState { copy(orderList = it.toPresentation()) }
                filterOrders(state.value.orderList, state.value.selectedStatus)
            },
            onError = { updateState { copy(error = it) } },
            onLoading = { updateState { copy(isLoading = it.isLoading) }}
        )
    }

    private fun filterOrders(
        orders: List<OrderModel>,
        status: OrderStatusEnum
    ){
        updateState { copy( filteredOrderList = orders.filter { it.status == status }) }
    }
}