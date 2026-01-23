package com.example.composetemplate.ui.screen.detail

import android.util.Log
import com.example.composetemplate.domain.usecase.order.FetchOrdersByIdUseCase
import com.example.composetemplate.domain.usecase.order.UpdateOrderStatusUseCase
import com.example.composetemplate.ui.common.BaseViewModel
import com.example.composetemplate.ui.screen.common.model.OrderStatusEnum
import com.example.composetemplate.ui.screen.detail.mapper.toDomain
import com.example.composetemplate.ui.screen.home.mapper.order.toPresentation
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class DetailViewModel @Inject constructor(
    private val fetchOrdersByIdUseCase: FetchOrdersByIdUseCase,
    private val updateOrderStatusUseCase: UpdateOrderStatusUseCase
) : BaseViewModel<DetailState, DetailEvent, DetailSideEffect>(DetailState()){

    override fun onEvent(event: DetailEvent) {
        when(event){
            is DetailEvent.FetchOrderById -> fetchOrderById(event.orderId)
            is DetailEvent.SelectStatus -> updateState { copy( selectedStatus = event.status) }
            is DetailEvent.UpdateOrderStatus -> updateOrderStatus(event.orderId, event.status)
        }
    }

    private fun fetchOrderById(orderId : Int){
        handleResponse(
            apiCall = { fetchOrdersByIdUseCase(orderId)},
            onSuccess = { updateState { copy(order = it.toPresentation()) } },
            onError = { updateState { copy( error = it ) }},
            onLoading = { updateState { copy( isLoading = it.isLoading) } }
        )
    }

    private fun updateOrderStatus(orderId : Int, status: OrderStatusEnum){
        handleResponse(
            apiCall = { updateOrderStatusUseCase(orderId, status.toDomain())},
            onSuccess = { emitSideEffect(DetailSideEffect.NavigateToHome) },
            onError = { Log.d("ERROR", it) },
            onLoading = { updateState { copy( isLoading = it.isLoading) }}
        )
    }
}