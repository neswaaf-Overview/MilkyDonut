package com.example.milkydonut

import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.widget.LinearLayout
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch

class ApiActivity : AppCompatActivity() {

    private lateinit var container: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val halaman = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 24, 24, 24)
            setBackgroundColor(android.graphics.Color.rgb(255, 248, 243))
        }

        val judul = TextView(this).apply {
            text = "Daftar Pengguna ♡"
            textSize = 24f
            setTextColor(android.graphics.Color.rgb(100, 60, 45))
            gravity = Gravity.CENTER
        }

        val loading = ProgressBar(this)

        container = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
        }

        halaman.addView(judul)
        halaman.addView(loading)
        halaman.addView(container)

        setContentView(halaman)

        ambilData(loading)
    }

    private fun ambilData(loading: ProgressBar) {
        lifecycleScope.launch {
            try {
                val daftarUser = ApiClient.api.getUsers()

                loading.visibility = View.GONE

                daftarUser.forEach { user ->
                    val kartu = TextView(this@ApiActivity).apply {
                        text = "${user.name}\n${user.email}\n${user.phone}\n${user.website}"
                        textSize = 15f
                        setTextColor(android.graphics.Color.DKGRAY)
                        setPadding(20, 20, 20, 20)
                        setBackgroundColor(android.graphics.Color.WHITE)
                    }

                    val jarak = LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                    )

                    jarak.setMargins(0, 12, 0, 12)
                    container.addView(kartu, jarak)
                }

            } catch (e: Exception) {
                loading.visibility = View.GONE

                Toast.makeText(
                    this@ApiActivity,
                    "Gagal mengambil data: ${e.message}",
                    Toast.LENGTH_LONG
                ).show()
            }
        }
    }
}
