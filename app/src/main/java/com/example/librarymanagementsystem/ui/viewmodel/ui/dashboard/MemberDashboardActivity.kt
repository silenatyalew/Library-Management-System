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
import com.example.librarymanagementsystem.ui.features.BorrowingHistoryActivity

class MemberDashboardActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_member_dashboard)

        val tvWelcome = findViewById<TextView>(R.id.tvWelcome)
        val btnSearch = findViewById<Button>(R.id.btnSearch)
        val btnHistory = findViewById<Button>(R.id.btnHistory)
        val btnLogout = findViewById<Button>(R.id.btnLogout)

        tvWelcome.text = "Member Dashboard"

        btnSearch.setOnClickListener {
            startActivity(Intent(this, BookManagementActivity::class.java))
        }

        btnHistory.setOnClickListener {
            startActivity(Intent(this, BorrowingHistoryActivity::class.java))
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
