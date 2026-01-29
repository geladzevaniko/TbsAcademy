package com.example.composetemplate.domain.usecase.story

import com.example.composetemplate.FakeDate.fakePostList
import com.example.composetemplate.FakeDate.fakeStoryList
import com.example.composetemplate.domain.common.Resource
import com.example.composetemplate.domain.repository.post.PostRepository
import com.example.composetemplate.domain.repository.story.StoryRepository
import com.example.composetemplate.domain.usecase.post.FetchPostUserCase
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
class FetchStoryUseCaseTest {

    private val repository: StoryRepository = mockk()
    private lateinit var useCase: FetchStoryUseCase

    @Before
    fun setup() {
        useCase = FetchStoryUseCase(repository)
    }

    @Test
    fun `invoke returns success flow from repository`() = runTest {
        // GIVEN
        val story = fakeStoryList()
        coEvery { repository.fetchStory() } returns flowOf(
            Resource.Success(story)
        )

        // WHEN
        val result = useCase().first()

        // THEN
        assertTrue(result is Resource.Success)
        assertEquals(story, (result as Resource.Success).data)

        coVerify(exactly = 1) { repository.fetchStory() }
    }

    @Test
    fun `invoke returns error flow from repository`() = runTest {
        // GIVEN
        val errorMessage = "Network error"
        coEvery { repository.fetchStory() } returns flowOf(
            Resource.Error(errorMessage)
        )

        // WHEN
        val result = useCase().first()

        // THEN
        assertTrue(result is Resource.Error)
        assertEquals(errorMessage, (result as Resource.Error).errorMessage)

        coVerify { repository.fetchStory() }
    }

    @Test
    fun `invoke returns loading flow from repository`() = runTest {
        // GIVEN
        coEvery { repository.fetchStory() } returns flowOf(
            Resource.Loader(true)
        )

        // WHEN
        val result = useCase().first()

        // THEN
        assertTrue(result is Resource.Loader)
        assertTrue((result as Resource.Loader).isLoading)

        coVerify { repository.fetchStory() }
    }
}