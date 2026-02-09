package com.madhwanikritika.repoworld.viewModel

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class SplashViewModel : ViewModel() {

    private val _navigateToHomeScreen = mutableStateOf(false)
    val navigateToHomeScreen: State<Boolean> = _navigateToHomeScreen

    fun initiateSplashScreen() {
        viewModelScope.launch {
            delay(2000L)
            _navigateToHomeScreen.value = true
        }
    }
}