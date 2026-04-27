package com.example.iot
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity


class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // DI MAIN ACTIVITY
        setContentView(R.layout.activity_main) // Pakai layout LOGIN

        val btnUnlock = findViewById<Button>(R.id.btnUnlock)
        val etPasskey = findViewById<EditText>(R.id.etPasskey)

        btnUnlock.setOnClickListener {
            if (etPasskey.text.toString() == "24B-UTB") {
                val intent = Intent(this, DashboardActivity::class.java)
                startActivity(intent)
                finish()
            }
        }
    }
}