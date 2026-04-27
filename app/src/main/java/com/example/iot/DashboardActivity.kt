package com.example.iot
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView

class DashboardActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)
        // 1. HUBUNGKAN SEMUA TOMBOL
        val cardGate = findViewById<Button>(R.id.cardGate)
        val btnViewLogs = findViewById<Button>(R.id.btnViewLogs)
        val btnPanic = findViewById<Button>(R.id.btnPanic)

// 2. TOMBOL GATE
        cardGate.setOnClickListener {
            Toast.makeText(this, "Gate is secured by ESP32", Toast.LENGTH_SHORT).show()
        }

// 3. TOMBOL LOGS
        btnViewLogs.setOnClickListener {
            val intent = Intent(this, LogsActivity::class.java)
            startActivity(intent)
        }

// 4. TOMBOL PANIC
        btnPanic.setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle("EMERGENCY")
                .setMessage("Are you sure you want to trigger the alarm?")
                .setPositiveButton("YES") { _, _ ->
                    Toast.makeText(this, "ALARM ACTIVE!", Toast.LENGTH_LONG).show()
                }
                .setNegativeButton("CANCEL", null)
                .show()
        }
    }
}