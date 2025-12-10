package com.example.myapplicationasyura

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import com.example.myapplicationasyura.R
import com.google.android.material.floatingactionbutton.FloatingActionButton

class DetailAppointment : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail_appointment)

        // === INIT VIEW ===
        val toolbar = findViewById<Toolbar>(R.id.toolbarDetail)
        val tvName = findViewById<TextView>(R.id.tvDetailName)
        val tvDate = findViewById<TextView>(R.id.tvDetailDate)
        val tvTime = findViewById<TextView>(R.id.tvDetailTime)
        val tvComplaint = findViewById<TextView>(R.id.tvDetailComplaint)
        val tvStatus = findViewById<TextView>(R.id.tvDetailStatus)
        val tvDoctor = findViewById<TextView>(R.id.tvDetailDoctor)

        val btnDelete = findViewById<Button>(R.id.btnDeleteAppointment)
        val btnEdit = findViewById<FloatingActionButton>(R.id.btnEdit)

        // === NAVIGATION ===
        toolbar.setNavigationOnClickListener { finish() }

        // === SET DATA (sementara statis sesuai XML) ===
        tvName.text = "Hanifatul Nadiva"
        tvDate.text = "2025-12-12"
        tvTime.text = "10:00"
        tvComplaint.text = "sakit hati"
        tvStatus.text = "selesai"
        tvDoctor.text = "Ortho"

        // === BUTTON ACTION ===
        btnDelete.setOnClickListener {
            // sementara hanya finish
            finish()
        }

        btnEdit.setOnClickListener {
            // buka halaman edit kalau nanti ada
            // startActivity(Intent(this, EditAppointment::class.java))
        }
    }
}
