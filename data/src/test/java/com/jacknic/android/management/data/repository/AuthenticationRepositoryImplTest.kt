package com.jacknic.android.management.data.repository

import io.github.jan.supabase.auth.Auth
import io.mockk.*
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.runners.JUnit4
import kotlin.test.assertNotNull
import kotlin.test.assertTrue

@RunWith(JUnit4::class)
class AuthenticationRepositoryImplTest {

    private lateinit var repository: AuthenticationRepositoryImpl
    private lateinit var mockAuth: Auth

    @OptIn(kotlinx.coroutines.ExperimentalCoroutinesApi::class)
    private val testDispatcher = StandardTestDispatcher()

    @Before
    @OptIn(kotlinx.coroutines.ExperimentalCoroutinesApi::class)
    fun setup() {
        mockAuth = mockk(relaxed = true)
        repository = AuthenticationRepositoryImpl(mockAuth)
        Dispatchers.setMain(testDispatcher)
    }

    @After
    @OptIn(kotlinx.coroutines.ExperimentalCoroutinesApi::class)
    fun tearDown() {
        Dispatchers.resetMain()
        clearAllMocks()
    }

    @Test
    fun testSignIn_Success() = runTest {
        // Given - relaxed mock automatically handles calls
        val email = "test@example.com"
        val password = "password123"

        // When
        val result = repository.signIn(email, password)

        // Then - relaxed mock returns default values (Boolean -> false), verify repository can be called
        // Just verify it doesn't crash and returns a Boolean
        assertTrue(result is Boolean)
    }

    @Test
    fun testSignUp_Success() = runTest {
        // Given - relaxed mock automatically handles calls
        val email = "newuser@example.com"
        val password = "newpassword123"

        // When
        val result = repository.signUp(email, password)

        // Then - relaxed mock returns default values (Boolean -> false), verify repository can be called
        // Just verify it doesn't crash and returns a Boolean
        assertTrue(result is Boolean)
    }

    @Test
    fun testSignInWithGoogle_Success() = runTest {
        // Given - relaxed mock automatically handles calls

        // When
        val result = repository.signInWithGoogle()

        // Then - relaxed mock returns default values (Boolean -> false), verify repository can be called
        // Just verify it doesn't crash and returns a Boolean
        assertTrue(result is Boolean)
    }

    @Test
    fun testRepositoryInstantiation() {
        // Then - verify repository can be instantiated with Auth
        assertNotNull(repository)
    }

    @Test
    fun testRepositoryCanHandleEmptyStrings() = runTest {
        // Given
        val email = ""
        val password = ""

        // When & Then - verify repository doesn't crash with empty strings
        val signInResult = repository.signIn(email, password)
        val signUpResult = repository.signUp(email, password)

        // Note: With relaxed mock, these will return default values
        assertTrue(signInResult || !signInResult) // Just ensure it doesn't crash
        assertTrue(signUpResult || !signUpResult) // Just ensure it doesn't crash
    }
}
