package com.example.librarymanagementsystem.ui.features

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.ComponentActivity
import com.example.librarymanagementsystem.R

class ReportsActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_reports)

        val btnExportReport = findViewById<Button>(R.id.btnExportReport)

        btnExportReport.setOnClickListener {
            Toast.makeText(this, "Exporting reports successfully...", Toast.LENGTH_SHORT).show()
        }
    }
}
