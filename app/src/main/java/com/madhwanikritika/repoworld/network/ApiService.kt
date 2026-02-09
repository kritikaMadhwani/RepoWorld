package com.madhwanikritika.repoworld.network

import com.madhwanikritika.repoworld.network.model.UserProfile
import com.madhwanikritika.repoworld.network.model.UserRepository
import retrofit2.http.GET
import retrofit2.http.Path

interface ApiService {

    @GET("users/{username}")
    suspend fun getUserProfile(@Path("username") username: String): UserProfile

    @GET("users/{username}/repos")
    suspend fun getUserRepositories(@Path("username") username: String): List<UserRepository>
}