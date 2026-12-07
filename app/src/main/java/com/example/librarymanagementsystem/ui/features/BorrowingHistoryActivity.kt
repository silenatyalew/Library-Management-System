package com.example.librarymanagementsystem.ui.features

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ListView
import androidx.activity.ComponentActivity
import com.example.librarymanagementsystem.R

class BorrowingHistoryActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_borrowing_history)

        val lvHistory = findViewById<ListView>(R.id.lvHistory)

        val history = listOf(
            "[Current] Android Programming | Borrowed: 2023-11-01 | Due: 2023-11-15 | Status: Active",
            "[Past] Data Structures | Borrowed: 2023-09-10 | Returned: 2023-09-24 | Status: Returned"
        )

        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, history)
        lvHistory.adapter = adapter
    }
}
