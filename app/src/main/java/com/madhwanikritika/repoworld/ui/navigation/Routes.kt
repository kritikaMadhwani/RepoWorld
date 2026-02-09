package com.madhwanikritika.repoworld.ui.navigation

sealed class Routes(val route: String) {
    data object SplashScreen : Routes("splash_screen")
    data object HomeScreen : Routes("home_screen")
    data object Details : Routes("details/{repoName}/{description}/{updatedAt}/{stars}/{totalForks}") {
        fun createRoute(
            repoName: String,
            description: String?,
            updatedAt: String?,
            stars: Int,
            totalForks: Int
        ): String {
            val safeDescription = description?.replace("/", "|") ?: "No description"
            val safeDate = updatedAt ?: "Unknown"
            return "details/$repoName/$safeDescription/$safeDate/$stars/$totalForks"
        }
    }
}
