package com.example.usercompose.network

import com.example.usercompose.model.User
import retrofit2.http.GET

interface ApiService {
    @GET("users")
    suspend fun getUsers(): List<User>
}