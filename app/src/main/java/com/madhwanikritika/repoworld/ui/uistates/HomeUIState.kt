package com.madhwanikritika.repoworld.ui.uistates

import com.madhwanikritika.repoworld.network.model.UserProfile
import com.madhwanikritika.repoworld.network.model.UserRepository

data class HomeUIState(
    val isLoading: Boolean = false,
    val userProfile: UserProfile? = null,
    val error: String? = null,
    val userRepositories: List<UserRepository> = emptyList()
)
