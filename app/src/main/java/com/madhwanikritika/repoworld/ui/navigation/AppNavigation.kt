package com.madhwanikritika.repoworld.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.madhwanikritika.repoworld.ui.screens.DetailsScreen
import com.madhwanikritika.repoworld.ui.screens.HomeScreen
import com.madhwanikritika.repoworld.ui.screens.SplashScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Routes.SplashScreen.route) {
        composable("splash_screen") {
            SplashScreen(
                onNavigateToHomeScreen = {
                    navController.navigate(Routes.HomeScreen.route)
                    {
                        popUpTo(Routes.SplashScreen.route) {
                            inclusive = true
                        }
                    }
                },
            )
        }
        composable(Routes.HomeScreen.route) {
            HomeScreen(
                onNavigateToDetailsScreen = { repoName, description, updatedAt, stars, totalForks ->
                    navController.navigate(
                        Routes.Details.createRoute(
                            repoName,
                            description,
                            updatedAt,
                            stars,
                            totalForks
                        )
                    )
                }
            )
        }
        composable(
            route = "details/{repoName}/{description}/{updatedAt}/{stars}/{totalForks}",
            arguments = listOf(
                navArgument("repoName") { type = NavType.StringType },
                navArgument("description") { type = NavType.StringType },
                navArgument("updatedAt") { type = NavType.StringType },
                navArgument("stars") { type = NavType.IntType },
                navArgument("totalForks") { type = NavType.IntType }
            )
        ) { backStackEntry ->
            val repoName = backStackEntry.arguments?.getString("repoName") ?: ""
            val description = backStackEntry.arguments?.getString("description")?.let {
                if (it == "No description") null else it.replace("|", "/")
            }
            val updatedAt = backStackEntry.arguments?.getString("language")?.let {
                if (it == "Unknown") null else it
            }
            val stars = backStackEntry.arguments?.getInt("stars") ?: 0

            val totalForks = backStackEntry.arguments?.getInt("totalForks") ?: 0


            DetailsScreen(
                repoName = repoName,
                description = description,
                updatedAt = updatedAt,
                stargazersCount = stars,
                totalForks = totalForks
            )
        }
    }
}