package com.example.librarymanagementsystem.ui.features

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ListView
import android.widget.Toast
import androidx.activity.ComponentActivity
import com.example.librarymanagementsystem.R

class MemberManagementActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_member_management)

        val btnAddMember = findViewById<Button>(R.id.btnAddMember)
        val lvMembers = findViewById<ListView>(R.id.lvMembers)

        val members = listOf(
            "ID: M001 | Alice Smith (CS Dept) - Active",
            "ID: M002 | Bob Jones (IT Dept) - Active",
            "ID: M003 | Charlie Brown (Engineering) - Suspended"
        )

        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, members)
        lvMembers.adapter = adapter

        btnAddMember.setOnClickListener {
            Toast.makeText(this, "Opening Member Registration form...", Toast.LENGTH_SHORT).show()
        }
    }
}
