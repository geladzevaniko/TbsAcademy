package com.example.composetemplate.ui.screen.home

import com.example.composetemplate.domain.common.Resource
import com.example.composetemplate.domain.model.order.Order
import com.example.composetemplate.domain.model.order.OrderStatus
import com.example.composetemplate.domain.usecase.order.FetchOrderUseCase
import com.example.composetemplate.ui.screen.common.model.OrderStatusEnum
import com.example.composetemplate.util.MainDispatcherRule
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import org.junit.Before
import org.junit.Rule
import io.mockk.coEvery
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.Test
import org.junit.Assert.assertEquals

@OptIn(ExperimentalCoroutinesApi::class)
class HomeViewModelTest {
    private fun fakeOrders(): List<Order> = listOf(
        Order(
            id = 1,
            status = OrderStatus.PENDING,
            orderNumber = "1524",
            data = "13/05/2025",
            trackingNumber = "IK287368838",
            quantity = 2,
            subtotal = 110
        ),
        Order(
            id = 2,
            status = OrderStatus.DELIVERED,
            orderNumber = "1829",
            data = "14/05/2025",
            trackingNumber = "IK287368839",
            quantity = 1,
            subtotal = 45
        ),
        Order(
            id = 3,
            status = OrderStatus.CANCELED,
            orderNumber = "1824",
            data = "10/05/2026",
            trackingNumber = "IK287368830",
            quantity = 3,
            subtotal = 150
        )
    )


    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private val fetchOrderUseCase: FetchOrderUseCase = mockk()

    private lateinit var viewModel: HomeViewModel

    @Before
    fun setUp() {
        viewModel = HomeViewModel(
            fetchOrderUseCase = fetchOrderUseCase
        )
    }

    @Test
    fun `when FetchOrders event then orderList and filteredOrderList updated`() = runTest {
        coEvery { fetchOrderUseCase() } returns flowOf(Resource.Success(fakeOrders()))

        viewModel.onEvent(HomeEvent.FetchOrders)

        advanceUntilIdle()

        val state = viewModel.state.value

        assertEquals(3, state.orderList.size)
        assertEquals(OrderStatusEnum.PENDING, state.selectedStatus)
        assertEquals(1, state.filteredOrderList.size)
        assertEquals(
            OrderStatusEnum.PENDING,
            state.filteredOrderList.first().status
        )
    }

}
