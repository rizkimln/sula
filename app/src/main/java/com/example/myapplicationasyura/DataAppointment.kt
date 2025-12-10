package com.example.myapplicationasyura

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.cardview.widget.CardView
import com.google.android.material.floatingactionbutton.FloatingActionButton

class DataAppointment : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_data_appointment)

        val toolbar = findViewById<Toolbar>(R.id.toolbarAppointment)
        val btnAdd = findViewById<FloatingActionButton>(R.id.btnAddAppointment)
        val card = findViewById<CardView>(R.id.cardAppointment)

        toolbar.setNavigationOnClickListener { finish() }

        btnAdd.setOnClickListener {
            startActivity(Intent(this, TambahAppointment::class.java))
        }

        card.setOnClickListener {
            startActivity(Intent(this, DetailAppointment::class.java))
        }
    }
}
