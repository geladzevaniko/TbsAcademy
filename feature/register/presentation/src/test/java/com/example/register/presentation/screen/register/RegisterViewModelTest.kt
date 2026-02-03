package com.example.register.presentation.screen.register

import app.cash.turbine.test
import com.example.core.domain.util.Resource
import com.example.register.domain.model.FieldModel
import com.example.register.domain.usecase.FetchFieldUseCase
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class RegisterViewModelTest {

    private lateinit var viewModel: RegisterViewModel
    private lateinit var fetchFieldUseCase: FetchFieldUseCase
    private val testDispatcher = StandardTestDispatcher()

    private val mockFieldsList = listOf(
        listOf(
            FieldModel(
                fieldId = 1,
                hint = "Email",
                required = true,
                isActive = true,
                fieldType = "text"
            ),
            FieldModel(
                fieldId = 2,
                hint = "Phone",
                required = false,
                isActive = true,
                fieldType = "text"
            )
        ),
        listOf(
            FieldModel(
                fieldId = 3,
                hint = "FullName",
                required = true,
                isActive = true,
                fieldType = "text"
            )
        )
    )

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        fetchFieldUseCase = mockk()
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `init should fetch fields successfully`() = runTest {
        // Given
        coEvery { fetchFieldUseCase() } returns flow {
            emit(Resource.Success(mockFieldsList))
        }

        // When
        viewModel = RegisterViewModel(fetchFieldUseCase)
        testDispatcher.scheduler.advanceUntilIdle()

        // Then
        val state = viewModel.state.value
        assertEquals(3, state.fieldGroup.flatten().size)
        assertEquals(false, state.isLoading)
        assertEquals(null, state.error)
    }

    @Test
    fun `init should handle fetch fields error`() = runTest {
        // Given
        val errorMessage = "Network error"
        coEvery { fetchFieldUseCase() } returns flow {
            emit(Resource.Error(errorMessage))
        }

        // When
        viewModel = RegisterViewModel(fetchFieldUseCase)
        testDispatcher.scheduler.advanceUntilIdle()

        // Then
        val state = viewModel.state.value
        assertEquals(errorMessage, state.error)
        assertEquals(false, state.isLoading)
    }

    @Test
    fun `init should update loading state`() = runTest {
        // Given
        coEvery { fetchFieldUseCase() } returns flow {
            emit(Resource.Loader(true))
        }

        // When
        viewModel = RegisterViewModel(fetchFieldUseCase)
        testDispatcher.scheduler.advanceUntilIdle()

        // Then
        val state = viewModel.state.value
        assertEquals(true, state.isLoading)
    }

    @Test
    fun `OnFieldChange should update field value`() = runTest {
        // Given
        coEvery { fetchFieldUseCase() } returns flow {
            emit(Resource.Success(mockFieldsList))
        }
        viewModel = RegisterViewModel(fetchFieldUseCase)
        testDispatcher.scheduler.advanceUntilIdle()

        // When
        viewModel.onEvent(RegisterEvent.OnFieldChange(id = 1, value = "test@email.com"))
        testDispatcher.scheduler.advanceUntilIdle()

        // Then
        val state = viewModel.state.value
        assertEquals("test@email.com", state.fieldValues[1])
    }

    @Test
    fun `OnFieldChange should update multiple field values`() = runTest {
        // Given
        coEvery { fetchFieldUseCase() } returns flow {
            emit(Resource.Success(mockFieldsList))
        }
        viewModel = RegisterViewModel(fetchFieldUseCase)
        testDispatcher.scheduler.advanceUntilIdle()

        // When
        viewModel.onEvent(RegisterEvent.OnFieldChange(id = 1, value = "test@email.com"))
        viewModel.onEvent(RegisterEvent.OnFieldChange(id = 2, value = "555-1234"))
        viewModel.onEvent(RegisterEvent.OnFieldChange(id = 3, value = "John Doe"))
        testDispatcher.scheduler.advanceUntilIdle()

        // Then
        val state = viewModel.state.value
        assertEquals("test@email.com", state.fieldValues[1])
        assertEquals("555-1234", state.fieldValues[2])
        assertEquals("John Doe", state.fieldValues[3])
    }

    @Test
    fun `OnFieldChange should overwrite existing value`() = runTest {
        // Given
        coEvery { fetchFieldUseCase() } returns flow {
            emit(Resource.Success(mockFieldsList))
        }
        viewModel = RegisterViewModel(fetchFieldUseCase)
        testDispatcher.scheduler.advanceUntilIdle()

        // When
        viewModel.onEvent(RegisterEvent.OnFieldChange(id = 1, value = "old@email.com"))
        viewModel.onEvent(RegisterEvent.OnFieldChange(id = 1, value = "new@email.com"))
        testDispatcher.scheduler.advanceUntilIdle()

        // Then
        val state = viewModel.state.value
        assertEquals("new@email.com", state.fieldValues[1])
    }

    @Test
    fun `OnRegisterClick should emit snackbar when required fields are empty`() = runTest {
        // Given
        coEvery { fetchFieldUseCase() } returns flow {
            emit(Resource.Success(mockFieldsList))
        }
        viewModel = RegisterViewModel(fetchFieldUseCase)
        testDispatcher.scheduler.advanceUntilIdle()

        // When & Then
        viewModel.sideEffect.test {
            viewModel.onEvent(RegisterEvent.OnRegisterClick)
            testDispatcher.scheduler.advanceUntilIdle()

            val sideEffect = awaitItem()
            assertTrue(sideEffect is RegisterSideEffect.ShowSnackBar)
            val message = (sideEffect as RegisterSideEffect.ShowSnackBar).message
            assertTrue(message.contains("Email"))
            assertTrue(message.contains("FullName"))
        }
    }

    @Test
    fun `OnRegisterClick should emit snackbar with specific missing field`() = runTest {
        // Given
        coEvery { fetchFieldUseCase() } returns flow {
            emit(Resource.Success(mockFieldsList))
        }
        viewModel = RegisterViewModel(fetchFieldUseCase)
        testDispatcher.scheduler.advanceUntilIdle()

        viewModel.onEvent(RegisterEvent.OnFieldChange(id = 1, value = "test@email.com"))
        testDispatcher.scheduler.advanceUntilIdle()

        // When & Then
        viewModel.sideEffect.test {
            viewModel.onEvent(RegisterEvent.OnRegisterClick)
            testDispatcher.scheduler.advanceUntilIdle()

            val sideEffect = awaitItem()
            assertTrue(sideEffect is RegisterSideEffect.ShowSnackBar)
            val message = (sideEffect as RegisterSideEffect.ShowSnackBar).message
            assertEquals("FullName", message)
        }
    }

    @Test
    fun `OnRegisterClick should not emit snackbar when all required fields are filled`() = runTest {
        // Given
        coEvery { fetchFieldUseCase() } returns flow {
            emit(Resource.Success(mockFieldsList))
        }
        viewModel = RegisterViewModel(fetchFieldUseCase)
        testDispatcher.scheduler.advanceUntilIdle()

        viewModel.onEvent(RegisterEvent.OnFieldChange(id = 1, value = "test@email.com"))
        viewModel.onEvent(RegisterEvent.OnFieldChange(id = 3, value = "John Doe"))
        testDispatcher.scheduler.advanceUntilIdle()

        // When & Then
        viewModel.sideEffect.test {
            viewModel.onEvent(RegisterEvent.OnRegisterClick)
            testDispatcher.scheduler.advanceUntilIdle()

            expectNoEvents()
        }

        val state = viewModel.state.value
        Assert.assertEquals(null, state.error)
    }

    @Test
    fun `OnRegisterClick should ignore optional fields`() = runTest {
        // Given
        coEvery { fetchFieldUseCase() } returns flow {
            emit(Resource.Success(mockFieldsList))
        }
        viewModel = RegisterViewModel(fetchFieldUseCase)
        testDispatcher.scheduler.advanceUntilIdle()

        viewModel.onEvent(RegisterEvent.OnFieldChange(id = 1, value = "test@email.com"))
        viewModel.onEvent(RegisterEvent.OnFieldChange(id = 3, value = "John Doe"))
        testDispatcher.scheduler.advanceUntilIdle()

        // When & Then
        viewModel.sideEffect.test {
            viewModel.onEvent(RegisterEvent.OnRegisterClick)
            testDispatcher.scheduler.advanceUntilIdle()

            expectNoEvents()
        }
    }

    @Test
    fun `OnRegisterClick should trim whitespace from field values`() = runTest {
        // Given
        coEvery { fetchFieldUseCase() } returns flow {
            emit(Resource.Success(mockFieldsList))
        }
        viewModel = RegisterViewModel(fetchFieldUseCase)
        testDispatcher.scheduler.advanceUntilIdle()

        viewModel.onEvent(RegisterEvent.OnFieldChange(id = 1, value = "   "))
        viewModel.onEvent(RegisterEvent.OnFieldChange(id = 3, value = "  "))
        testDispatcher.scheduler.advanceUntilIdle()

        // When & Then
        viewModel.sideEffect.test {
            viewModel.onEvent(RegisterEvent.OnRegisterClick)
            testDispatcher.scheduler.advanceUntilIdle()

            val sideEffect = awaitItem()
            assertTrue(sideEffect is RegisterSideEffect.ShowSnackBar)
            val message = (sideEffect as RegisterSideEffect.ShowSnackBar).message
            assertTrue(message.contains("Email"))
            assertTrue(message.contains("FullName"))
        }
    }

    @Test
    fun `OnRegisterClick should handle inactive fields`() = runTest {
        // Given
        val fieldsWithInactive = listOf(
            listOf(
                FieldModel(
                    fieldId = 1,
                    hint = "Email",
                    required = true,
                    isActive = false,
                    fieldType = "text"
                ),
                FieldModel(
                    fieldId = 2,
                    hint = "FullName",
                    required = true,
                    isActive = true,
                    fieldType = "text"
                )
            )
        )

        coEvery { fetchFieldUseCase() } returns flow {
            emit(Resource.Success(fieldsWithInactive))
        }
        viewModel = RegisterViewModel(fetchFieldUseCase)
        testDispatcher.scheduler.advanceUntilIdle()

        viewModel.onEvent(RegisterEvent.OnFieldChange(id = 2, value = "John Doe"))
        testDispatcher.scheduler.advanceUntilIdle()

        // When & Then
        viewModel.sideEffect.test {
            viewModel.onEvent(RegisterEvent.OnRegisterClick)
            testDispatcher.scheduler.advanceUntilIdle()

            expectNoEvents()
        }
    }

    @Test
    fun `state should have correct initial values`() = runTest {
        // Given
        coEvery { fetchFieldUseCase() } returns flow {
            emit(Resource.Success(mockFieldsList))
        }

        // When
        viewModel = RegisterViewModel(fetchFieldUseCase)
        testDispatcher.scheduler.advanceUntilIdle()

        // Then
        val state = viewModel.state.value
        assertEquals(false, state.isLoading)
        Assert.assertEquals(null, state.error)
        assertTrue(state.fieldValues.isEmpty())
    }

    @Test
    fun `OnRegisterClick with empty fieldGroup should not crash`() = runTest {
        // Given
        val emptyFieldsList: List<List<FieldModel>> = emptyList()
        coEvery { fetchFieldUseCase() } returns flow {
            emit(Resource.Success(emptyFieldsList))
        }
        viewModel = RegisterViewModel(fetchFieldUseCase)
        testDispatcher.scheduler.advanceUntilIdle()

        // When & Then
        viewModel.sideEffect.test {
            viewModel.onEvent(RegisterEvent.OnRegisterClick)
            testDispatcher.scheduler.advanceUntilIdle()

            expectNoEvents()
        }
    }

    @Test
    fun `OnRegisterClick should handle fields with text property`() = runTest {
        // Given
        val fieldsWithText = listOf(
            listOf(
                FieldModel(
                    fieldId = 1,
                    hint = "Email",
                    text = "Prefilled email",
                    required = true,
                    isActive = true,
                    fieldType = "text"
                )
            )
        )

        coEvery { fetchFieldUseCase() } returns flow {
            emit(Resource.Success(fieldsWithText))
        }
        viewModel = RegisterViewModel(fetchFieldUseCase)
        testDispatcher.scheduler.advanceUntilIdle()

        // When & Then
        viewModel.sideEffect.test {
            viewModel.onEvent(RegisterEvent.OnRegisterClick)
            testDispatcher.scheduler.advanceUntilIdle()

            val sideEffect = awaitItem()
            assertTrue(sideEffect is RegisterSideEffect.ShowSnackBar)
        }
    }

    @Test
    fun `OnRegisterClick should handle fields with keyboard and icon properties`() = runTest {
        // Given
        val fieldsWithExtraProps = listOf(
            listOf(
                FieldModel(
                    fieldId = 1,
                    hint = "Email",
                    required = true,
                    isActive = true,
                    fieldType = "email",
                    keyboard = "email",
                    icon = "ic_email"
                )
            )
        )

        coEvery { fetchFieldUseCase() } returns flow {
            emit(Resource.Success(fieldsWithExtraProps))
        }
        viewModel = RegisterViewModel(fetchFieldUseCase)
        testDispatcher.scheduler.advanceUntilIdle()

        viewModel.onEvent(RegisterEvent.OnFieldChange(id = 1, value = "test@email.com"))
        testDispatcher.scheduler.advanceUntilIdle()

        // When & Then
        viewModel.sideEffect.test {
            viewModel.onEvent(RegisterEvent.OnRegisterClick)
            testDispatcher.scheduler.advanceUntilIdle()

            expectNoEvents()
        }
    }
}