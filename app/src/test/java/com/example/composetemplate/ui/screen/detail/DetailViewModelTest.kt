package com.example.composetemplate.ui.screen.detail

import com.example.composetemplate.domain.common.Resource
import com.example.composetemplate.domain.usecase.order.FetchOrdersByIdUseCase
import com.example.composetemplate.domain.usecase.order.UpdateOrderStatusUseCase
import com.example.composetemplate.ui.screen.common.model.OrderStatusEnum
import com.example.composetemplate.ui.screen.home.mapper.order.toPresentation
import com.example.composetemplate.util.MainDispatcherRule
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class DetailViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private val fetchOrdersByIdUseCase: FetchOrdersByIdUseCase = mockk()
    private val updateOrderStatusUseCase: UpdateOrderStatusUseCase = mockk()
    private lateinit var viewModel: DetailViewModel

    private val fakeOrderPresentation = FakeOrderPresentation(
        id = 1,
        status = OrderStatusEnum.PENDING,
        orderNumber = "1524",
        data = "13/05/2025",
        trackingNumber = "IK287368838",
        quantity = 2,
        subtotal = 110
    )


    @Before
    fun setUp() {
        viewModel = DetailViewModel(
            fetchOrdersByIdUseCase = fetchOrdersByIdUseCase,
            updateOrderStatusUseCase = updateOrderStatusUseCase
        )
    }

    @Test
    fun `when FetchOrderById event then state updated`() = runTest {
        val orderId = 1
        coEvery { fetchOrdersByIdUseCase(orderId) } returns flowOf(
            Resource.Success(fakeOrderPresentation.toDomain())
        )
        viewModel.onEvent(DetailEvent.FetchOrderById(orderId))
        advanceUntilIdle()

        val expectedOrderPresentation = fakeOrderPresentation.toDomain().toPresentation()

        val state = viewModel.state.value
        assertEquals(expectedOrderPresentation, state.order)
        assertEquals(false, state.isLoading)
    }

    @Test
    fun `when FetchOrderById returns error then state error is updated`() = runTest {
        val orderId = 1
        val errorMsg = "Network Error"
        coEvery { fetchOrdersByIdUseCase(orderId) } returns flowOf(Resource.Error(errorMsg))

        viewModel.onEvent(DetailEvent.FetchOrderById(orderId))
        advanceUntilIdle()

        val state = viewModel.state.value
        assertEquals(errorMsg, state.error)
        assertEquals(null, state.order)
        assertEquals(false, state.isLoading)
    }

    data class FakeOrderPresentation(
        val id: Int,
        val status: OrderStatusEnum,
        val orderNumber: String,
        val data: String,
        val trackingNumber: String,
        val quantity: Int,
        val subtotal: Int
    )

    // Fake mapper for testing
    fun FakeOrderPresentation.toDomain() = com.example.composetemplate.domain.model.order.Order(
        id = this.id,
        status = when (this.status) {
            OrderStatusEnum.PENDING -> com.example.composetemplate.domain.model.order.OrderStatus.PENDING
            OrderStatusEnum.DELIVERED -> com.example.composetemplate.domain.model.order.OrderStatus.DELIVERED
            OrderStatusEnum.CANCELED -> com.example.composetemplate.domain.model.order.OrderStatus.CANCELED
        },
        orderNumber = this.orderNumber,
        data = this.data,
        trackingNumber = this.trackingNumber,
        quantity = this.quantity,
        subtotal = this.subtotal
    )

}
