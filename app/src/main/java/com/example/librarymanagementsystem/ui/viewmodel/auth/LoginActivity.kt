package com.example.librarymanagementsystem.ui.viewmodel.auth

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.ComponentActivity
import com.example.librarymanagementsystem.R
import com.example.librarymanagementsystem.data.SessionManager
import com.example.librarymanagementsystem.data.remote.ApiResponse
import com.example.librarymanagementsystem.data.remote.LoginRequest
import com.example.librarymanagementsystem.data.remote.RetrofitClient
import com.example.librarymanagementsystem.ui.dashboard.AdminDashboardActivity
import com.example.librarymanagementsystem.ui.dashboard.LibrarianDashboardActivity
import com.example.librarymanagementsystem.ui.dashboard.MemberDashboardActivity
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class LoginActivity : ComponentActivity() {

    private lateinit var sessionManager: SessionManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        sessionManager = SessionManager(this)

        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val tvRegister = findViewById<TextView>(R.id.tvRegister)

        btnLogin.setOnClickListener {
            val email = etEmail.text.toString().trim()
            val password = etPassword.text.toString().trim()

            if (email.isEmpty()) {
                etEmail.error = "Please enter your username or email"
                return@setOnClickListener
            }

            if (password.isEmpty()) {
                etPassword.error = "Please enter your password"
                return@setOnClickListener
            }

            btnLogin.isEnabled = false
            btnLogin.text = "Authenticating with Backend..."

            val request = LoginRequest(email = email, password = password)

            // Perform Backend REST API Login (MySQL + PDO)
            RetrofitClient.api.login(request).enqueue(object : Callback<ApiResponse> {
                override fun onResponse(call: Call<ApiResponse>, response: Response<ApiResponse>) {
                    btnLogin.isEnabled = true
                    btnLogin.text = "Login"

                    val result = response.body()
                    if (response.isSuccessful && result?.success == true && result.user != null) {
                        Toast.makeText(this@LoginActivity, result.message ?: "Login Successful", Toast.LENGTH_SHORT).show()
                        
                        val user = result.user
                        sessionManager.saveUser(user.id, user.full_name, user.email, user.role)
                        navigateToRoleDashboard(user.role)
                    } else {
                        Toast.makeText(this@LoginActivity, result?.message ?: "Invalid email or password", Toast.LENGTH_LONG).show()
                    }
                }

                override fun onFailure(call: Call<ApiResponse>, t: Throwable) {
                    btnLogin.isEnabled = true
                    btnLogin.text = "Login"

                    // If backend is offline, allow demo test fallback based on email
                    Toast.makeText(this@LoginActivity, "Backend Connection Error: ${t.message}", Toast.LENGTH_LONG).show()
                    
                    // Demo fallback for testing without live server
                    if (email.contains("admin", ignoreCase = true)) {
                        sessionManager.saveUser(1, "Administrator", email, "admin")
                        navigateToRoleDashboard("admin")
                    } else if (email.contains("librarian", ignoreCase = true)) {
                        sessionManager.saveUser(2, "Librarian", email, "librarian")
                        navigateToRoleDashboard("librarian")
                    } else {
                        sessionManager.saveUser(3, "Library Member", email, "member")
                        navigateToRoleDashboard("member")
                    }
                }
            })
        }

        tvRegister.setOnClickListener {
            val intent = Intent(this, RegisterActivity::class.java)
            startActivity(intent)
        }
    }

    private fun navigateToRoleDashboard(role: String) {
        val intent = when (role.trim().lowercase()) {
            "admin" -> Intent(this, AdminDashboardActivity::class.java)
            "librarian" -> Intent(this, LibrarianDashboardActivity::class.java)
            else -> Intent(this, MemberDashboardActivity::class.java)
        }
        startActivity(intent)
        finish()
    }
}
