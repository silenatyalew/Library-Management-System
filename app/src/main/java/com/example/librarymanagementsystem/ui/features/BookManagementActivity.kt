package com.example.librarymanagementsystem.ui.features

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ListView
import androidx.activity.ComponentActivity
import com.example.librarymanagementsystem.R

class BookManagementActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_book_management)

        val btnAddBook = findViewById<Button>(R.id.btnAddBook)
        val lvBooks = findViewById<ListView>(R.id.lvBooks)

        val sampleBooks = listOf(
            "Java Programming\nAuthor: James Gosling\nISBN: 978-123456\nStatus: Available",
            "Python for Everyone\nAuthor: Mark Lutz\nISBN: 978-654321\nStatus: Available",
            "Database Systems\nAuthor: Abraham Silberschatz\nISBN: 978-111111\nStatus: Available"
        )

        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, sampleBooks)
        lvBooks.adapter = adapter

        btnAddBook.setOnClickListener {
            startActivity(Intent(this, AddBookActivity::class.java))
        }
    }
}
