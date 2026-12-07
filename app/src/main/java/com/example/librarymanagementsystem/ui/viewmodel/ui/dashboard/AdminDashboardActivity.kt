package com.example.librarymanagementsystem.ui.viewmodel.ui.dashboard

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.ComponentActivity
import com.example.librarymanagementsystem.R
import com.example.librarymanagementsystem.ui.viewmodel.auth.LoginActivity
import com.example.librarymanagementsystem.ui.features.BookManagementActivity
import com.example.librarymanagementsystem.ui.features.MemberManagementActivity
import com.example.librarymanagementsystem.ui.features.ReportsActivity

class AdminDashboardActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_admin_dashboard)

        val tvWelcome = findViewById<TextView>(R.id.tvWelcome)
        val btnBooks = findViewById<Button>(R.id.btnBooks)
        val btnMembers = findViewById<Button>(R.id.btnMembers)
        val btnReports = findViewById<Button>(R.id.btnReports)
        val btnLogout = findViewById<Button>(R.id.btnLogout)

        tvWelcome.text = "Admin Dashboard"

        btnBooks.setOnClickListener {
            startActivity(Intent(this, BookManagementActivity::class.java))
        }

        btnMembers.setOnClickListener {
            startActivity(Intent(this, MemberManagementActivity::class.java))
        }

        btnReports.setOnClickListener {
            startActivity(Intent(this, ReportsActivity::class.java))
        }

        btnLogout.setOnClickListener {
            Toast.makeText(this, "Logged out successfully", Toast.LENGTH_SHORT).show()
            val intent = Intent(this, LoginActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }
    }
}
