package com.example.service.data

import com.example.service.domain.UserModel
import retrofit2.Response
import retrofit2.http.GET

interface ApiService {
    @GET("users")
    suspend fun getUsers(): Response<List<UserModel>>
}