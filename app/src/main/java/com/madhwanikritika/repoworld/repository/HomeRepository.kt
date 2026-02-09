package com.madhwanikritika.repoworld.repository

import com.madhwanikritika.repoworld.network.RetrofitInstance
import com.madhwanikritika.repoworld.network.model.UserProfile
import com.madhwanikritika.repoworld.network.model.UserRepository

class HomeRepository {

    private val api = RetrofitInstance.api

    suspend fun getUserProfile(userName: String): UserProfile {
        val response = api.getUserProfile(userName)
        return UserProfile(
            avatarUrl = response.avatarUrl,
            name = response.name
        )
    }

    suspend fun getUserRepositories(userName: String): List<UserRepository> {
        val repositories = api.getUserRepositories(userName)
        return repositories.map {
            UserRepository(
                name = it.name,
                description = it.description,
                updatedAt = it.updatedAt,
                stargazersCount = it.stargazersCount,
                forks = it.forks
            )
        }
    }
}