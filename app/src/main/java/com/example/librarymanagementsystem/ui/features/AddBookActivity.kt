package com.example.librarymanagementsystem.ui.features

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.ComponentActivity
import com.example.librarymanagementsystem.R

class AddBookActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_book)

        val etTitle = findViewById<EditText>(R.id.etTitle)
        val etIsbn = findViewById<EditText>(R.id.etIsbn)
        val etAuthor = findViewById<EditText>(R.id.etAuthor)
        val etPublisher = findViewById<EditText>(R.id.etPublisher)
        val etYear = findViewById<EditText>(R.id.etYear)
        val etCategory = findViewById<EditText>(R.id.etCategory)
        val etDescription = findViewById<EditText>(R.id.etDescription)
        val btnSaveBook = findViewById<Button>(R.id.btnSaveBook)

        btnSaveBook.setOnClickListener {
            val title = etTitle.text.toString().trim()
            val isbn = etIsbn.text.toString().trim()
            val author = etAuthor.text.toString().trim()

            if (title.isEmpty() || isbn.isEmpty() || author.isEmpty()) {
                Toast.makeText(this, "Please fill in required fields (Title, ISBN, Author)", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Book '$title' saved successfully!", Toast.LENGTH_LONG).show()
                finish()
            }
        }
    }
}
