package com.example.service.data

import com.example.service.domain.UserModel
import com.example.service.domain.UsersRepository
import retrofit2.HttpException
import java.io.IOException

class UsersRepositoryImpl(
    private val apiService: ApiService
) : UsersRepository {

    override suspend fun loadUsers(): Result<List<UserModel>> {
        return try {
            val response = apiService.getUsers()
            if (response.isSuccessful) {
                response.body()?.let {
                    Result.success(it)
                } ?: Result.failure(Exception("Empty response body"))
            } else {
                Result.failure(Exception("HTTP error: ${response.code()} ${response.message()}"))
            }
        } catch (e: IOException) {
            Result.failure(Exception("Network error: ${e.message}"))
        } catch (e: HttpException) {
            Result.failure(Exception("HTTP exception: ${e.message}"))
        } catch (e: Exception) {
            Result.failure(Exception("Unknown error: ${e.message}"))
        }
    }
}