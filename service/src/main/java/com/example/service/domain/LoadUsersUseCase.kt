package com.example.service.domain

class LoadUsersUseCase(
    private val usersRepository: UsersRepository
) {
    suspend fun execute(): Result<List<UserModel>> {
        return usersRepository.loadUsers()
    }
}