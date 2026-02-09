package com.madhwanikritika.repoworld.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.madhwanikritika.repoworld.viewModel.SplashViewModel

/**
 * This displays the Splash(introduction) for the Application
 */

@Composable
fun SplashScreen(onNavigateToHomeScreen: () -> Unit, viewModel: SplashViewModel = viewModel()) {

    LaunchedEffect(Unit) {
        viewModel.initiateSplashScreen()
    }

    LaunchedEffect(viewModel.navigateToHomeScreen.value) {
        if (viewModel.navigateToHomeScreen.value) {
            onNavigateToHomeScreen()
        }
    }
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White), contentAlignment = Alignment.Center
    ) {
        Text(
            text = "Welcome to RepoWorld!",
            modifier = Modifier.Companion,
            fontSize = 30.sp,
            color = Color.Blue,
            fontWeight = FontWeight.Bold
        )
    }
}