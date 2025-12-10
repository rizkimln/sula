package com.example.myapplicationasyura

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button


class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnPasien = findViewById<Button>(R.id.btnPasien)
        val btnPasien2 = findViewById<Button>(R.id.btnPasien2)
        val btnAppointment = findViewById<Button>(R.id.btnAppointment)


        // Jika tombol pasien diklik → masuk ke PasienActivity
        btnPasien.setOnClickListener {
            startActivity(Intent(this, DataPasien::class.java))
        }

        btnPasien2.setOnClickListener {
            startActivity(Intent(this, DataPasien::class.java))
        }

        btnAppointment.setOnClickListener {
            startActivity(Intent(this, DataAppointment::class.java))
        }
    }
}
