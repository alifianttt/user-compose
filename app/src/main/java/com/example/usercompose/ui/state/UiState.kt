package com.example.usercompose.ui.state

import com.example.usercompose.model.User

data class UiState (
    val isLoading: Boolean = false,
    val users: List<User> = emptyList(),
    val error: String? = null
)