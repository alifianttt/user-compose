package com.example.usercompose.viewmodel

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.usercompose.network.UserRepository
import com.example.usercompose.ui.state.UiState
import kotlinx.coroutines.launch

class UserViewModel(private val repository: UserRepository) : ViewModel(){
    private val _uiState = mutableStateOf(UiState())
    val uiState: State<UiState> = _uiState


    init {
        loadUsers()
    }


    private fun loadUsers() {
        viewModelScope.launch {
            _uiState.value = UiState(isLoading = true)
            try {
                val users = repository.fetchUsers()
                _uiState.value = UiState(users = users)
            } catch (e: Exception) {
                _uiState.value = UiState(
                    error = e.message ?: "Terjadi kesalahan"
                )
            }
        }
    }
}