package com.example.composetemplate.domain.usecase

import com.example.composetemplate.TestData.fakeLocationList
import com.example.composetemplate.domain.common.Resource
import com.example.composetemplate.domain.model.Location
import com.example.composetemplate.domain.repository.LocationRepository
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import junit.framework.TestCase.assertEquals
import junit.framework.TestCase.assertTrue
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class FetchLocationUseCaseTest {

    private lateinit var repository: LocationRepository
    private lateinit var useCase: FetchLocationUseCase

    @Before
    fun setup() {
        repository = mockk()
        useCase = FetchLocationUseCase(repository)
    }

    @Test
    fun `invoke returns success flow from repository`() = runTest {
        // GIVEN
        val domainList = fakeLocationList()
        coEvery { repository.fetchLocation() } returns flowOf(Resource.Success(domainList))

        // WHEN
        val flow = useCase()
        val result = flow.first()

        // THEN
        assertTrue(result is Resource.Success)
        assertEquals(domainList, (result as Resource.Success).data)
        coVerify { repository.fetchLocation() }
    }

    @Test
    fun `invoke returns error flow from repository`() = runTest {
        // GIVEN
        val errorMessage = "Network error"
        coEvery { repository.fetchLocation() } returns flowOf(Resource.Error(errorMessage))

        // WHEN
        val flow = useCase()
        val result = flow.first()

        // THEN
        assertTrue(result is Resource.Error)
        assertEquals(errorMessage, (result as Resource.Error).errorMessage)
        coVerify { repository.fetchLocation() }
    }

    @Test
    fun `invoke returns loading flow from repository`() = runTest {
        // GIVEN
        coEvery { repository.fetchLocation() } returns flowOf(Resource.Loader(true))

        // WHEN
        val flow = useCase()
        val result = flow.first()

        // THEN
        assertTrue(result is Resource.Loader)
        assertTrue((result as Resource.Loader).isLoading)
        coVerify { repository.fetchLocation() }
    }

}