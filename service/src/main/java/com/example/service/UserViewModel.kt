package com.example.service

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.service.domain.LoadUsersUseCase
import com.example.service.domain.UserModel
import kotlinx.coroutines.launch

class UserViewModel(
    private val loadUsersUseCase: LoadUsersUseCase
) : ViewModel() {

    private val _users = mutableStateOf<List<UserModel>>(emptyList())
    val users: State<List<UserModel>> = _users

    private val _isLoading = mutableStateOf(false)
    val isLoading: State<Boolean> = _isLoading

    private val _error = mutableStateOf<String?>(null)
    val error: State<String?> = _error

    init {
        loadUsers()
    }

    fun loadUsers() {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null

            val result = loadUsersUseCase.execute()

            _isLoading.value = false

            result.onSuccess { users ->
                _users.value = users
            }.onFailure { exception ->
                _error.value = exception.message ?: "Unknown error"
            }
        }
    }

    fun clearError() {
        _error.value = null
    }
}