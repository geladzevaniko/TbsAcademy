package com.example.composetemplate.data.remote.service.order

import com.example.composetemplate.data.remote.dto.order.OrderDto
import com.example.composetemplate.data.remote.service.order.EndpointConst.ORDER_ENDPOINT
import retrofit2.Response
import retrofit2.http.GET

interface OrderService {
    @GET(ORDER_ENDPOINT)
    suspend fun fetchOrder() : Response<List<OrderDto>>
}