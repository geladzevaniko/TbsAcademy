package com.example.composetemplate.ui.screen

import com.example.composetemplate.TestData.fakeLocationList
import com.example.composetemplate.domain.common.Resource
import com.example.composetemplate.domain.model.Location
import com.example.composetemplate.domain.usecase.FetchLocationUseCase
import com.example.composetemplate.ui.screen.home.HomeViewModel
import com.example.composetemplate.ui.screen.home.model.HomeEvent
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import junit.framework.TestCase.assertEquals
import junit.framework.TestCase.assertTrue
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class HomeViewModelTest {
    private val fetchLocationUseCase: FetchLocationUseCase = mockk()
    private lateinit var viewModel: HomeViewModel

    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setup(){
        Dispatchers.setMain(testDispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `init should fetch locations`() = runTest {
        //GIVEN
        coEvery { fetchLocationUseCase() } returns flowOf(
            Resource.Success(emptyList())
        )

        //WHEN
        viewModel = HomeViewModel(fetchLocationUseCase)
        testDispatcher.scheduler.advanceUntilIdle()

        //THEN
        coVerify { fetchLocationUseCase() }
    }

    @Test
    fun `ChangeTheme event should update isDark`() = runTest {
        //GIVEN
        coEvery { fetchLocationUseCase() } returns flowOf(
            Resource.Success(emptyList())
        )
        viewModel = HomeViewModel(fetchLocationUseCase)

        //WHEN
        viewModel.onEvent(HomeEvent.ChangeTheme(isDark = true))

        //THEN
        assertTrue(viewModel.state.value.isDark)
    }

    @Test
    fun `fetchLocations success updates locationList`() = runTest {
        // GIVEN
        val domainList = fakeLocationList()
        coEvery { fetchLocationUseCase() } returns flowOf(
            Resource.Success(domainList)
        )

        // WHEN
        viewModel = HomeViewModel(fetchLocationUseCase)
        testDispatcher.scheduler.advanceUntilIdle()

        // THEN
        val state = viewModel.state.value
        assertEquals(domainList.size, state.locationList.size)
    }

    @Test
    fun `fetchLocations loading updates isLoading state`() = runTest {
        // GIVEN
        coEvery { fetchLocationUseCase() } returns flowOf(
            Resource.Loader(true)
        )

        // WHEN
        viewModel = HomeViewModel(fetchLocationUseCase)
        testDispatcher.scheduler.advanceUntilIdle()

        // THEN
        val state = viewModel.state.value
        assertTrue(state.isLoading)
    }

    @Test
    fun `fetchLocations error updates error state`() = runTest {
        // GIVEN
        val errorMessage = "Network error"
        coEvery { fetchLocationUseCase() } returns flowOf(
            Resource.Error(errorMessage)
        )

        // WHEN
        viewModel = HomeViewModel(fetchLocationUseCase)
        testDispatcher.scheduler.advanceUntilIdle()

        // THEN
        val state = viewModel.state.value
        assertEquals(errorMessage, state.error)
    }

}
