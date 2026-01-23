package com.example.composetemplate.data.remote.service.order

import com.example.composetemplate.data.remote.dto.order.OrderDto
import com.example.composetemplate.data.remote.dto.order.StatusUpdateDto
import com.example.composetemplate.data.remote.service.order.EndpointConst.ORDER_ENDPOINT
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.PATCH
import retrofit2.http.Path

interface OrderService {
    @GET(ORDER_ENDPOINT)
    suspend fun fetchOrder() : Response<List<OrderDto>>

    @GET("$ORDER_ENDPOINT/{id}")
    suspend fun fetchOrderById(
        @Path("id") id: Int
    ): Response<OrderDto>

    @PATCH("$ORDER_ENDPOINT/{id}")
    suspend fun updateOrderStatus(
        @Path("id") id: Int,
        @Body statusUpdate: StatusUpdateDto
    ): Response<OrderDto>

}