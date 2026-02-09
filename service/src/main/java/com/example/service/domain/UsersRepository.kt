package com.example.service.domain

interface UsersRepository {
    suspend fun loadUsers(): Result<List<UserModel>>
}