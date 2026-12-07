package com.example.librarymanagementsystem.ui.viewmodel.auth

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import androidx.activity.ComponentActivity
import com.example.librarymanagementsystem.R

class RegisterActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_register)

        val etFullName = findViewById<EditText>(R.id.etFullName)
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val spRole = findViewById<Spinner>(R.id.spRole)
        val btnRegister = findViewById<Button>(R.id.btnRegister)

        // Registration button
        btnRegister.setOnClickListener {

            val name = etFullName.text.toString().trim()
            val email = etEmail.text.toString().trim()
            val password = etPassword.text.toString().trim()

            if (name.isEmpty()) {

                etFullName.error = "Enter your full name"

            } else if (email.isEmpty()) {

                etEmail.error = "Enter your email"

            } else if (password.isEmpty()) {

                etPassword.error = "Enter your password"

            } else if (password.length < 8) {

                etPassword.error = "Password must be at least 8 characters"

            } else {

                Toast.makeText(
                    this,
                    "Registration form completed",
                    Toast.LENGTH_SHORT
                ).show()

                // PHP registration API will be connected here
            }
        }
    }
}