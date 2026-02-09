package com.madhwanikritika.repoworld.network.model

import com.google.gson.annotations.SerializedName

data class UserProfile(

    @SerializedName("avatar_url")
    val avatarUrl: String,
    val name: String?
)