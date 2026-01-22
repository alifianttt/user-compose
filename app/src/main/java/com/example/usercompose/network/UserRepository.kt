package com.example.usercompose.network

import com.example.usercompose.model.User

class UserRepository(private val apiService: ApiService) {
    suspend fun fetchUsers(): List<User> = apiService.getUsers()
}