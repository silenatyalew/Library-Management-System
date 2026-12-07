package com.example.librarymanagementsystem.data.model

data class BorrowRecord(
    val id: Int?,
    val bookId: Int,
    val memberId: Int,
    val borrowDate: String?,
    val dueDate: String?,
    val returnDate: String?,
    val bookTitle: String?,
    val memberName: String?
)
