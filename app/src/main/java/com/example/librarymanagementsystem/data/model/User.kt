package com.example.librarymanagementsystem.data.model

data class User(
    val id: Int?,
    val fullName: String,
    val email: String,
    val password: String,
    val role: String
)
