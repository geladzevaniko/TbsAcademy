package com.example.composetemplate.ui.screen.home

import com.example.composetemplate.FakeDate.fakePostList
import com.example.composetemplate.FakeDate.fakeStoryList
import com.example.composetemplate.MainDispatcherRule
import com.example.composetemplate.domain.common.Resource
import com.example.composetemplate.domain.usecase.post.FetchPostUserCase
import com.example.composetemplate.domain.usecase.story.FetchStoryUseCase
import com.example.composetemplate.domain.usecase.story.FetchStoryUseCaseTest
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import junit.framework.TestCase.assertEquals
import junit.framework.TestCase.assertFalse
import junit.framework.TestCase.assertTrue
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class HomeViewModelTest {
    @get:Rule
    val dispatcherRule = MainDispatcherRule()

    private lateinit var viewModel: HomeViewModel

    private val fetchStoryUseCase: FetchStoryUseCase = mockk()
    private val fetchPostUserCase: FetchPostUserCase = mockk()

    @Test
    fun `init fetches story and post successfully`() = runTest {
        // GIVEN
        coEvery { fetchStoryUseCase() } returns flowOf(
            Resource.Loader(true),
            Resource.Success(fakeStoryList()),
            Resource.Loader(false)
        )

        coEvery { fetchPostUserCase() } returns flowOf(
            Resource.Loader(true),
            Resource.Success(fakePostList()),
            Resource.Loader(false)
        )

        // WHEN
        viewModel = HomeViewModel(fetchStoryUseCase, fetchPostUserCase)

        // THEN
        val state = viewModel.state.value

        assertEquals(1, state.storyList.size)
        assertEquals(1, state.postList.size)
        assertFalse(state.isLoading)

        coVerify { fetchStoryUseCase() }
        coVerify { fetchPostUserCase() }
    }

    @Test
    fun `story error emits snackbar side effect`() = runTest {
        // GIVEN
        val errorMessage = "Story error"

        coEvery { fetchStoryUseCase() } returns flowOf(
            Resource.Error(errorMessage)
        )

        coEvery { fetchPostUserCase() } returns flowOf(
            Resource.Success(fakePostList())
        )

        // WHEN
        viewModel = HomeViewModel(fetchStoryUseCase, fetchPostUserCase)

        // THEN
        val sideEffect = viewModel.sideEffect.first()

        assertTrue(sideEffect is HomeSideEffect.ShowSnackBar)
        assertEquals(errorMessage, (sideEffect as HomeSideEffect.ShowSnackBar).message)
    }

    @Test
    fun `post error emits snackbar side effect`() = runTest {
        // GIVEN
        val errorMessage = "Post error"

        coEvery { fetchStoryUseCase() } returns flowOf(
            Resource.Success(fakeStoryList())
        )

        coEvery { fetchPostUserCase() } returns flowOf(
            Resource.Error(errorMessage)
        )

        // WHEN
        viewModel = HomeViewModel(fetchStoryUseCase, fetchPostUserCase)

        // THEN
        val sideEffect = viewModel.sideEffect.first()

        assertTrue(sideEffect is HomeSideEffect.ShowSnackBar)
        assertEquals(errorMessage, (sideEffect as HomeSideEffect.ShowSnackBar).message)
    }

    @Test
    fun `loading state updates correctly`() = runTest {
        // GIVEN
        coEvery { fetchStoryUseCase() } returns flowOf(
            Resource.Loader(true),
            Resource.Loader(false)
        )

        coEvery { fetchPostUserCase() } returns flowOf(
            Resource.Loader(true),
            Resource.Loader(false)
        )

        // WHEN
        viewModel = HomeViewModel(fetchStoryUseCase, fetchPostUserCase)

        // THEN
        val state = viewModel.state.value
        assertFalse(state.isLoading)
    }
}

