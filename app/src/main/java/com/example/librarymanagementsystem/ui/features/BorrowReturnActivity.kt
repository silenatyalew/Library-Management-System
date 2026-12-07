package com.example.librarymanagementsystem.ui.features

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ListView
import android.widget.Toast
import androidx.activity.ComponentActivity
import com.example.librarymanagementsystem.R

class BorrowReturnActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_borrow_return)

        val btnBorrowBook = findViewById<Button>(R.id.btnBorrowBook)
        val btnReturnBook = findViewById<Button>(R.id.btnReturnBook)
        val lvBorrowRecords = findViewById<ListView>(R.id.lvBorrowRecords)

        val records = listOf(
            "Book: Android Programming | Member: Alice Smith | Due: 2023-11-15",
            "Book: Database Systems | Member: Bob Jones | Due: 2023-11-20"
        )

        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, records)
        lvBorrowRecords.adapter = adapter

        btnBorrowBook.setOnClickListener {
            Toast.makeText(this, "Opening Book Issue / Borrow dialog...", Toast.LENGTH_SHORT).show()
        }

        btnReturnBook.setOnClickListener {
            Toast.makeText(this, "Opening Book Return processing...", Toast.LENGTH_SHORT).show()
        }
    }
}
