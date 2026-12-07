package com.example.librarymanagementsystem.data.remote

data class ApiResponse(
    val success: Boolean,
    val message: String,
    val token: String? = null,
    val user: User? = null
)

data class User(
    val id: Int,
    val full_name: String,
    val email: String,
    val role: String
)