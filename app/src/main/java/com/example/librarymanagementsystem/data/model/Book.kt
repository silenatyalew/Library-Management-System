package com.example.librarymanagementsystem.data.model

data class Book(
    val id: Int?,
    val title: String,
    val author: String,
    val isbn: String,
    val quantity: Int,
    val availableQuantity: Int?
)
