package com.example.milkydonut

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET

data class User(
    val id: Int,
    val name: String,
    val email: String,
    val phone: String,
    val website: String
)

interface ApiService {
    @GET("users")
    suspend fun getUsers(): List<User>
}

object ApiClient {
    private const val BASE_URL = "https://jsonplaceholder.typicode.com/"

    val api: ApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }
}
