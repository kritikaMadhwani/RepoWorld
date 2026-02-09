package com.madhwanikritika.repoworld.network.model

import com.google.gson.annotations.SerializedName

data class UserRepository(
    val name: String,
    val description: String?,
    val forks: Int,
    @SerializedName("stargazers_count")
    val stargazersCount: Int,
    @SerializedName("updated_at")
    val updatedAt : String?
)
