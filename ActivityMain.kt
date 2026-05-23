package com.mobprog.kalkulatorapp

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class ActivityMain : AppCompatActivity() {

    @SuppressLint("SetTextI18n", "MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val et1 = findViewById<EditText>(R.id.etAngka1)
        val et2 = findViewById<EditText>(R.id.etAngka2)
        val tvHasil = findViewById<TextView>(R.id.tvHasilBesar)

        // 1. Fungsi Validasi Input
        fun valid(): Pair<Double, Double>? {
            val s1 = et1.text.toString()
            val s2 = et2.text.toString()
            if (s1.isEmpty() || s2.isEmpty()) {
                Toast.makeText(this, "Isi angka dulu!", Toast.LENGTH_SHORT).show()
                return null
            }
            val a1 = s1.toDouble()
            val a2 = s2.toDouble()
            if (a1 >= 100 || a2 >= 100) {
                Toast.makeText(this, "Maksimal angka 99!", Toast.LENGTH_SHORT).show()
                return null
            }
            return Pair(a1, a2)
        }

        // 2. FUNGSI PINTAR: Menghilangkan .0 jika angka bulat
        @SuppressLint("DefaultLocale")
        fun tampilkan(hasil: Double) {
            if (hasil % 1 == 0.0) {
                // Jika angka bulat (misal 40.0), ubah ke Long agar .0 hilang (jadi 40)
                tvHasil.text = hasil.toLong().toString()
            } else {
                // Jika angka desimal (misal 3.333), batasi 2 angka di belakang koma (3.33)
                tvHasil.text = String.format("%.2f", hasil)
            }
        }

        // 3. Logika Tombol-Tombol
        findViewById<Button>(R.id.btnTambah).setOnClickListener {
            valid()?.let { tampilkan(it.first + it.second) }
        }

        findViewById<Button>(R.id.btnKurang).setOnClickListener {
            valid()?.let { tampilkan(it.first - it.second) }
        }

        findViewById<Button>(R.id.btnKali).setOnClickListener {
            valid()?.let { tampilkan(it.first * it.second) }
        }

        findViewById<Button>(R.id.btnBagi).setOnClickListener {
            valid()?.let {
                if (it.second == 0.0) {
                    tvHasil.text = "Error"
                    Toast.makeText(this, "Tidak bisa bagi 0!", Toast.LENGTH_SHORT).show()
                } else {
                    tampilkan(it.first / it.second)
                }
            }
        }

        findViewById<Button>(R.id.btnReset).setOnClickListener {
            et1.setText("")
            et2.setText("")
            tvHasil.text = "0"
            Toast.makeText(this, "Direset", Toast.LENGTH_SHORT).show()
        }
    }
}