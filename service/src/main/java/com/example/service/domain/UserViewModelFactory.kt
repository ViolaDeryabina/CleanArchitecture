package com.example.service

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.service.data.ApiService
import com.example.service.data.RetrofitInstance
import com.example.service.data.UsersRepositoryImpl
import com.example.service.domain.LoadUsersUseCase
import com.example.service.domain.UsersRepository

class UserViewModelFactory : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (!modelClass.isAssignableFrom(UserViewModel::class.java)) {
            throw IllegalArgumentException("Unknown ViewModel class")
        }

        // Создаем зависимости вручную
        val apiService = RetrofitInstance.create()
        val repository: UsersRepository = UsersRepositoryImpl(apiService)
        val useCase = LoadUsersUseCase(repository)

        return UserViewModel(useCase) as T
    }
}