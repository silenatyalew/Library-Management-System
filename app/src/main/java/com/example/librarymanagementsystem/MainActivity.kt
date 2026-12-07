package com.example.librarymanagementsystem

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.lifecycle.ViewModelProvider
import com.example.librarymanagementsystem.ui.viewmodel.LibraryViewModel

class MainActivity : ComponentActivity() {

    private val viewModel by lazy {
        ViewModelProvider(this)[LibraryViewModel::class.java]
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnBooks = findViewById<Button>(R.id.btnBooks)
        val btnMembers = findViewById<Button>(R.id.btnMembers)
        val btnBorrow = findViewById<Button>(R.id.btnBorrow)
        val tvStatus = findViewById<TextView>(R.id.tvStatus)

        btnBooks.setOnClickListener {
            Toast.makeText(this, "Books Management (MVVM / API)", Toast.LENGTH_SHORT).show()
            viewModel.loadBooks()
        }

        btnMembers.setOnClickListener {
            Toast.makeText(this, "Members Management (MVVM / API)", Toast.LENGTH_SHORT).show()
            viewModel.loadMembers()
        }

        btnBorrow.setOnClickListener {
            Toast.makeText(this, "Borrow / Return Management", Toast.LENGTH_SHORT).show()
        }

        // Observe ViewModel LiveData
        viewModel.isLoading.observe(this) { loading ->
            if (loading == true) {
                tvStatus.text = "Status: Loading data from backend..."
            }
        }

        viewModel.books.observe(this) { books ->
            if (!books.isNullOrEmpty()) {
                tvStatus.text = "Status: Loaded ${books.size} books successfully."
            }
        }

        viewModel.errorMessage.observe(this) { error ->
            if (!error.isNullOrEmpty()) {
                tvStatus.text = "Status: Offline / API Error (Ensure PHP server is running)"
            }
        }
    }
}
