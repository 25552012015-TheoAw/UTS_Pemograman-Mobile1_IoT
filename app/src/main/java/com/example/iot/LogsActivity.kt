package com.example.iot
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class LogsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_logs)

        // Simulasi loading data dari sistem keamanan
        Toast.makeText(this, "Fetching logs from database...", Toast.LENGTH_LONG).show()
    }
}