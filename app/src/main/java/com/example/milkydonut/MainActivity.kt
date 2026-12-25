package com.example.milkydonut

import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.GridLayout
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import com.google.android.material.button.MaterialButton
import com.google.android.material.card.MaterialCardView

class MainActivity : AppCompatActivity() {

    private lateinit var tvSkor: TextView
    private lateinit var tvDonat: TextView

    private fun dp(n: Int): Int {
        return (n * resources.displayMetrics.density).toInt()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        AppCompatDelegate.setDefaultNightMode(
            AppCompatDelegate.MODE_NIGHT_NO
        )

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvSkor = findViewById(R.id.tvSkor)
        tvDonat = findViewById(R.id.tvDonat)

        val grid = findViewById<GridLayout>(R.id.grid)
        val btnAcak = findViewById<MaterialButton>(R.id.btnAcak)

        grid.removeAllViews()

        for (rasa in daftarRasa) {
            grid.addView(buatKartu(rasa))
        }

        btnAcak.setOnClickListener {
            val rasa = daftarRasa.random()
            pilihRasa(rasa)
        }
    }

    override fun onResume() {
        super.onResume()

        tvSkor.text = "⭐ Skor: ${Skor.poin}"
        tvDonat.text = "🍩 Donat jadi: ${Skor.donat}"
    }

    private fun pilihRasa(rasa: Rasa) {
        val intent = Intent(this, RakitActivity::class.java)
        intent.putExtra("rasa", rasa.nama)
        startActivity(intent)
    }

    private fun buatKartu(rasa: Rasa): View {

        val kartu = MaterialCardView(this).apply {
            radius = dp(24).toFloat()
            cardElevation = dp(3).toFloat()
            setCardBackgroundColor(Color.WHITE)

            strokeColor = rasa.tepi
            strokeWidth = dp(2)

            isClickable = true
            isFocusable = true

            layoutParams = GridLayout.LayoutParams(
                GridLayout.spec(GridLayout.UNDEFINED, 1f),
                GridLayout.spec(GridLayout.UNDEFINED, 1f)
            ).apply {
                width = 0
                height = ViewGroup.LayoutParams.WRAP_CONTENT
                setMargins(dp(7), dp(7), dp(7), dp(7))
            }
        }

        val isi = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(dp(10), dp(18), dp(10), dp(18))
        }

        val donat = DonutView(this).apply {
            glaze = rasa.warna
            toppings = listOf("Meses")

            layoutParams = LinearLayout.LayoutParams(
                dp(105),
                dp(105)
            )
        }

        val nama = TextView(this).apply {
            text = rasa.nama
            textSize = 17f
            setTypeface(null, Typeface.BOLD)
            setTextColor(Color.parseColor("#754653"))
            gravity = Gravity.CENTER
            setPadding(0, dp(12), 0, 0)
        }

        val keterangan = TextView(this).apply {
            text = "Pilih rasa ini ♡"
            textSize = 11f
            setTextColor(Color.parseColor("#B58B91"))
            gravity = Gravity.CENTER
            setPadding(0, dp(4), 0, 0)
        }

        isi.addView(donat)
        isi.addView(nama)
        isi.addView(keterangan)

        kartu.addView(isi)

        kartu.setOnClickListener {
            pilihRasa(rasa)
        }

        return kartu
    }
}
