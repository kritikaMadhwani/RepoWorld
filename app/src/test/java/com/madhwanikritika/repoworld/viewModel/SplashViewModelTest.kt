package com.madhwanikritika.repoworld.viewModel

import junit.framework.TestCase.assertFalse
import junit.framework.TestCase.assertTrue
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceTimeBy
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before
import org.junit.Test

class SplashViewModelTest {

    private lateinit var viewModel: SplashViewModel
    private val testDispatcher = StandardTestDispatcher()

    @OptIn(ExperimentalCoroutinesApi::class)
    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        viewModel = SplashViewModel()
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    @Test
    fun testNavigationAfterDelay() = runTest {
        assertFalse(viewModel.navigateToHomeScreen.value)
        viewModel.initiateSplashScreen()
        advanceTimeBy(2001L)
        assertTrue(viewModel.navigateToHomeScreen.value)
    }

    @Test
    fun testNavigationBeforeDelayCompletes() = runTest {
        viewModel.initiateSplashScreen()
        testScheduler.advanceTimeBy(1000L)
        testScheduler.runCurrent()
        assertFalse(viewModel.navigateToHomeScreen.value)
    }

}