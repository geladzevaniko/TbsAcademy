package com.example.composetemplate.domain.usecase.post

import com.example.composetemplate.FakeDate.fakePostList
import com.example.composetemplate.domain.common.Resource
import com.example.composetemplate.domain.repository.post.PostRepository
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import junit.framework.TestCase.assertTrue
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Before
import kotlin.test.Test
import kotlin.test.assertEquals

@OptIn(ExperimentalCoroutinesApi::class)
class FetchPostUserCaseTest {

    private val repository: PostRepository = mockk()
    private lateinit var useCase: FetchPostUserCase

    @Before
    fun setup() {
        useCase = FetchPostUserCase(repository)
    }

    @Test
    fun `invoke returns success flow from repository`() = runTest {
        // GIVEN
        val posts = fakePostList()
        coEvery { repository.fetchPost() } returns flowOf(
            Resource.Success(posts)
        )

        // WHEN
        val result = useCase().first()

        // THEN
        assertTrue(result is Resource.Success)
        assertEquals(posts, (result as Resource.Success).data)

        coVerify(exactly = 1) { repository.fetchPost() }
    }

    @Test
    fun `invoke returns error flow from repository`() = runTest {
        // GIVEN
        val errorMessage = "Network error"
        coEvery { repository.fetchPost() } returns flowOf(
            Resource.Error(errorMessage)
        )

        // WHEN
        val result = useCase().first()

        // THEN
        assertTrue(result is Resource.Error)
        assertEquals(errorMessage, (result as Resource.Error).errorMessage)

        coVerify { repository.fetchPost() }
    }

    @Test
    fun `invoke returns loading flow from repository`() = runTest {
        // GIVEN
        coEvery { repository.fetchPost() } returns flowOf(
            Resource.Loader(true)
        )

        // WHEN
        val result = useCase().first()

        // THEN
        assertTrue(result is Resource.Loader)
        assertTrue((result as Resource.Loader).isLoading)

        coVerify { repository.fetchPost() }
    }
}