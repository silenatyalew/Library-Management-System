package com.example.librarymanagementsystem.ui

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.activity.ComponentActivity
import com.example.librarymanagementsystem.R
import com.example.librarymanagementsystem.data.SessionManager
import com.example.librarymanagementsystem.ui.dashboard.AdminDashboardActivity
import com.example.librarymanagementsystem.ui.dashboard.LibrarianDashboardActivity
import com.example.librarymanagementsystem.ui.dashboard.MemberDashboardActivity
import com.example.librarymanagementsystem.ui.viewmodel.auth.LoginActivity

class SplashActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        val sessionManager = SessionManager(this)

        Handler(Looper.getMainLooper()).postDelayed({
            val intent = if (sessionManager.isLoggedIn()) {
                when (sessionManager.getUserRole()?.trim()?.lowercase()) {
                    "admin" -> Intent(this, AdminDashboardActivity::class.java)
                    "librarian" -> Intent(this, LibrarianDashboardActivity::class.java)
                    "member" -> Intent(this, MemberDashboardActivity::class.java)
                    else -> {
                        sessionManager.logout()
                        Intent(this, LoginActivity::class.java)
                    }
                }
            } else {
                Intent(this, LoginActivity::class.java)
            }

            startActivity(intent)
            finish()
        }, 1500)
    }
}
