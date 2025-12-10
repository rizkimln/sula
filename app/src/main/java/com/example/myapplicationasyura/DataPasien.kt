package com.example.myapplicationasyura

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.floatingactionbutton.FloatingActionButton

class DataPasien : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_data_pasien)

        // Hubungkan tombol tambah
        val btnAdd = findViewById<FloatingActionButton>(R.id.btnAdd)

        btnAdd.setOnClickListener {
            // Pindah ke halaman Tambah Pasien
            val intent = Intent(this, TambahPasien::class.java)
            startActivity(intent)
        }
    }
}

