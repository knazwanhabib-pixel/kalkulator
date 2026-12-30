package com.example.bob

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val angka1 = findViewById<EditText>(R.id.angka1)
        val angka2 = findViewById<EditText>(R.id.angka2)
        val hasil = findViewById<TextView>(R.id.hasil)

        val tambah = findViewById<Button>(R.id.tambah)
        val kurang = findViewById<Button>(R.id.kurang)
        val kali = findViewById<Button>(R.id.kali)
        val bagi = findViewById<Button>(R.id.bagi)
        val reset = findViewById<Button>(R.id.reset)

        fun hitung(operasi: String) {

            val a = angka1.text.toString().toDoubleOrNull()
            val b = angka2.text.toString().toDoubleOrNull()

            if (a == null || b == null) {
                Toast.makeText(
                    this,
                    "Masukkan kedua angka terlebih dahulu!",
                    Toast.LENGTH_SHORT
                ).show()
                return
            }

            val nilai = when (operasi) {
                "+" -> a + b
                "-" -> a - b
                "*" -> a * b
                "/" -> {
                    if (b == 0.0) {
                        Toast.makeText(
                            this,
                            "Tidak bisa dibagi dengan nol!",
                            Toast.LENGTH_SHORT
                        ).show()
                        return
                    }
                    a / b
                }
                else -> 0.0
            }

            hasil.text = "Hasil: $nilai"
        }

        tambah.setOnClickListener {
            hitung("+")
        }

        kurang.setOnClickListener {
            hitung("-")
        }

        kali.setOnClickListener {
            hitung("*")
        }

        bagi.setOnClickListener {
            hitung("/")
        }

        reset.setOnClickListener {
            angka1.text.clear()
            angka2.text.clear()
            hasil.text = "Hasil: "
        }
    }
}
