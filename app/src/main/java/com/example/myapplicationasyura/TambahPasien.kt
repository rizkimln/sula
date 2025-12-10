package com.example.myapplicationasyura

import android.app.DatePickerDialog
import android.os.Bundle
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import java.util.Calendar

class TambahPasien : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tambah_pasien)

        val inputTanggal = findViewById<EditText>(R.id.inputTanggal)
        val backButton = findViewById<android.widget.ImageView>(R.id.backButton)

        backButton.setOnClickListener {
            finish()
        }

        // Tanggal Lahir Picker
        inputTanggal.setOnClickListener {
            val c = Calendar.getInstance()
            val year = c.get(Calendar.YEAR)
            val month = c.get(Calendar.MONTH)
            val day = c.get(Calendar.DAY_OF_MONTH)

            val dialog = DatePickerDialog(this, { _, y, m, d ->
                inputTanggal.setText("$d-${m+1}-$y")
            }, year, month, day)

            dialog.show()
        }
    }
}