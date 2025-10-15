package com.example.a8137769assignment2

import com.example.a8137769assignment2.data.model.AuthResponse
import com.example.a8137769assignment2.data.repository.AuthRepository
import com.example.a8137769assignment2.ui.login.LoginViewModel
import com.example.a8137769assignment2.util.Resource
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.mockito.Mock
import org.mockito.Mockito.`when`
import org.mockito.MockitoAnnotations

@ExperimentalCoroutinesApi
class LoginViewModelTest {

    private lateinit var viewModel: LoginViewModel

    @Mock
    private lateinit var repository: AuthRepository

    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setUp() {
        MockitoAnnotations.openMocks(this)
        Dispatchers.setMain(testDispatcher)
        viewModel = LoginViewModel(repository)
    }

    @Test
    fun `when login is successful, loginState should be Success`() = runTest {
        val fakeResponse = AuthResponse(keypass = "architecture")
        `when`(repository.login("user", "pass")).thenReturn(Resource.Success(fakeResponse))

        viewModel.login("user", "pass")
        testDispatcher.scheduler.advanceUntilIdle()

        val state = viewModel.loginState.first()
        assertTrue(state is Resource.Success)
        assertEquals("architecture", state.data?.keypass)
    }

    @Test
    fun `when login fails, loginState should be Error`() = runTest {
        val errorMessage = "Authentication failed"
        `when`(repository.login("user", "fail")).thenReturn(Resource.Error(errorMessage))

        viewModel.login("user", "fail")
        testDispatcher.scheduler.advanceUntilIdle()

        val state = viewModel.loginState.first()
        assertTrue(state is Resource.Error)
        assertEquals(errorMessage, state.message)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }
}

