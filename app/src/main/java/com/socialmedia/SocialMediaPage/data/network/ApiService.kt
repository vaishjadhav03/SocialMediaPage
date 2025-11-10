package com.socialmedia.SocialMediaPage.data.network

import com.socialmedia.SocialMediaPage.data.models.UserResponse
import retrofit2.http.GET

interface ApiService {
    @GET("profile/refs/heads/main/data.json")
    suspend fun getUserProfile(): UserResponse
}