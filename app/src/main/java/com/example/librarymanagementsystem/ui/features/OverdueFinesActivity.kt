package com.example.librarymanagementsystem.ui.features

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ListView
import android.widget.Toast
import androidx.activity.ComponentActivity
import com.example.librarymanagementsystem.R

class OverdueFinesActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_overdue_fines)

        val btnPayFine = findViewById<Button>(R.id.btnPayFine)
        val lvOverdue = findViewById<ListView>(R.id.lvOverdue)

        val overdueList = listOf(
            "Book: Software Engineering | Member: Charlie | Overdue: 5 days | Fine: $10.00 | Unpaid"
        )

        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, overdueList)
        lvOverdue.adapter = adapter

        btnPayFine.setOnClickListener {
            Toast.makeText(this, "Recording fine payment status...", Toast.LENGTH_SHORT).show()
        }
    }
}
