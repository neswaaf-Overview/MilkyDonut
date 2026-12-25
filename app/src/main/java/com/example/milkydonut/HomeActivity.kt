package com.example.milkydonut

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class HomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        // Tombol Rakit Donat
        val btnRakit = findViewById<Button>(R.id.btnRakit)
        btnRakit.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
        }

        // Menu Koleksi Donat
        val btnKoleksi = findViewById<TextView>(R.id.btnKoleksi)
        btnKoleksi.setOnClickListener {
            startActivity(Intent(this, KoleksiActivity::class.java))
        }

        // Menu Resep Donat
        val btnResep = findViewById<TextView>(R.id.btnResep)
        btnResep.setOnClickListener {
            startActivity(Intent(this, ResepActivity::class.java))
        }

        // Menu Profil
        val btnProfile = findViewById<TextView>(R.id.btnProfile)
        btnProfile.setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }

        // Menu API
        val btnApi = findViewById<TextView>(R.id.btnApi)
        btnApi.setOnClickListener {
            startActivity(Intent(this, ApiActivity::class.java))
        }

        // Menu Gabungan P12
        val btnP12 = findViewById<TextView>(R.id.btnP12)
        btnP12.setOnClickListener {
            startActivity(Intent(this, P12Activity::class.java))
        }
    }
}
