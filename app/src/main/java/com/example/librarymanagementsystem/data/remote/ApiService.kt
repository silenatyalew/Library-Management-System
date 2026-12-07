package com.example.librarymanagementsystem.data.remote


import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.POST

data class LoginRequest(
    val email: String,
    val password: String
)

interface ApiService {

    @POST("login.php")
    fun login(
        @Body request: LoginRequest
    ): Call<ApiResponse>
}