package com.example.milkydonut

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.location.Location
import android.location.LocationManager
import android.os.Build
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class P12Activity : AppCompatActivity() {

    private lateinit var imagePreview: ImageView
    private lateinit var locationText: TextView

    private val channelId = "milky_donut_channel"
    private val notificationPermissionCode = 101
    private val locationPermissionCode = 102

    private val cameraLauncher =
        registerForActivityResult(ActivityResultContracts.TakePicturePreview()) { bitmap: Bitmap? ->
            if (bitmap != null) {
                imagePreview.setImageBitmap(bitmap)
                Toast.makeText(this, "Foto berhasil diambil", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Kamera dibatalkan", Toast.LENGTH_SHORT).show()
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        createNotificationChannel()
        setupLayout()
    }

    private fun setupLayout() {
        val mainLayout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 30, 24, 24)
            setBackgroundColor(0xFFFFF8F3.toInt())
            gravity = android.view.Gravity.CENTER_VERTICAL
        }

        val title = TextView(this).apply {
            text = "📱 Eksplorasi Fitur Perangkat"
            textSize = 23f
            setTextColor(0xFF85465D.toInt())
            setPadding(0, 0, 0, 12)
        }

        val description = TextView(this).apply {
            text = "Coba fitur notifikasi, kamera, dan lokasi pada perangkat."
            textSize = 15f
            setTextColor(0xFF795866.toInt())
            setPadding(0, 0, 0, 20)
        }

        imagePreview = ImageView(this).apply {
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                300
            )
            scaleType = ImageView.ScaleType.FIT_CENTER
            setBackgroundColor(0xFFF8DCE8.toInt())
        }

        val notificationButton = createButton("🔔 Tampilkan Notifikasi")
        val cameraButton = createButton("📷 Buka Kamera")
        val locationButton = createButton("📍 Tampilkan Lokasi")
        val backButton = createButton("⬅ Kembali")

        locationText = TextView(this).apply {
            text = "Informasi lokasi akan ditampilkan di sini."
            textSize = 15f
            setTextColor(0xFF85465D.toInt())
            setPadding(0, 18, 0, 18)
        }

        notificationButton.setOnClickListener {
            checkNotificationPermission()
        }

        cameraButton.setOnClickListener {
            cameraLauncher.launch(null)
        }

        locationButton.setOnClickListener {
            checkLocationPermission()
        }

        backButton.setOnClickListener {
            finish()
        }

        mainLayout.addView(title)
        mainLayout.addView(description)
        mainLayout.addView(notificationButton)
        mainLayout.addView(cameraButton)
        mainLayout.addView(imagePreview)
        mainLayout.addView(locationButton)
        mainLayout.addView(locationText)
        mainLayout.addView(backButton)

        // Membuat halaman memenuhi layar
        val scrollView = android.widget.ScrollView(this).apply {
            isFillViewport = true
            setBackgroundColor(0xFFFFF8F3.toInt())
        }

        scrollView.addView(
            mainLayout,
            android.widget.FrameLayout.LayoutParams(
                android.widget.FrameLayout.LayoutParams.MATCH_PARENT,
                android.widget.FrameLayout.LayoutParams.MATCH_PARENT
            )
        )

        setContentView(scrollView)
    }

    private fun createButton(buttonText: String): Button {
        return Button(this).apply {
            text = buttonText
            textSize = 15f
            setTextColor(0xFF85465D.toInt())
            setBackgroundColor(0xFFF8DCE8.toInt())

            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply {
                bottomMargin = 14
            }
        }
    }

    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                channelId,
                "Notifikasi MilkyDonut",
                NotificationManager.IMPORTANCE_DEFAULT
            ).apply {
                description = "Notifikasi dari aplikasi MilkyDonut"
            }

            val manager = getSystemService(Context.NOTIFICATION_SERVICE)
                    as NotificationManager

            manager.createNotificationChannel(channel)
        }
    }

    private fun checkNotificationPermission() {
        if (Build.VERSION.SDK_INT >= 33 &&
            ActivityCompat.checkSelfPermission(
                this,
                Manifest.permission.POST_NOTIFICATIONS
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            ActivityCompat.requestPermissions(
                this,
                arrayOf(Manifest.permission.POST_NOTIFICATIONS),
                notificationPermissionCode
            )
        } else {
            showNotification()
        }
    }

    private fun showNotification() {
        val notification = NotificationCompat.Builder(this, channelId)
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle("MilkyDonut")
            .setContentText("Halo! Fitur notifikasi berhasil dijalankan.")
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setAutoCancel(true)
            .build()

        try {
            NotificationManagerCompat.from(this)
                .notify(1, notification)

            Toast.makeText(
                this,
                "Notifikasi berhasil ditampilkan",
                Toast.LENGTH_SHORT
            ).show()
        } catch (e: SecurityException) {
            Toast.makeText(
                this,
                "Izin notifikasi belum diberikan",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    private fun checkLocationPermission() {
        val finePermission = ActivityCompat.checkSelfPermission(
            this,
            Manifest.permission.ACCESS_FINE_LOCATION
        )

        val coarsePermission = ActivityCompat.checkSelfPermission(
            this,
            Manifest.permission.ACCESS_COARSE_LOCATION
        )

        if (finePermission != PackageManager.PERMISSION_GRANTED &&
            coarsePermission != PackageManager.PERMISSION_GRANTED
        ) {
            ActivityCompat.requestPermissions(
                this,
                arrayOf(
                    Manifest.permission.ACCESS_FINE_LOCATION,
                    Manifest.permission.ACCESS_COARSE_LOCATION
                ),
                locationPermissionCode
            )
        } else {
            showLocation()
        }
    }

    private fun showLocation() {
        val locationManager =
            getSystemService(Context.LOCATION_SERVICE) as LocationManager

        try {
            var location: Location? = null

            if (ActivityCompat.checkSelfPermission(
                    this,
                    Manifest.permission.ACCESS_FINE_LOCATION
                ) == PackageManager.PERMISSION_GRANTED
            ) {
                location = locationManager.getLastKnownLocation(
                    LocationManager.GPS_PROVIDER
                )
            }

            if (location == null &&
                ActivityCompat.checkSelfPermission(
                    this,
                    Manifest.permission.ACCESS_COARSE_LOCATION
                ) == PackageManager.PERMISSION_GRANTED
            ) {
                location = locationManager.getLastKnownLocation(
                    LocationManager.NETWORK_PROVIDER
                )
            }

            if (location != null) {
                val date = SimpleDateFormat(
                    "dd-MM-yyyy HH:mm",
                    Locale.getDefault()
                ).format(Date(location.time))

                locationText.text =
                    "Informasi Lokasi\n\n" +
                            "Latitude: ${location.latitude}\n" +
                            "Longitude: ${location.longitude}\n" +
                            "Akurasi: ${location.accuracy} meter\n" +
                            "Waktu: $date"
            } else {
                locationText.text =
                    "Lokasi terakhir belum tersedia. " +
                            "Pastikan GPS atau layanan lokasi aktif, " +
                            "lalu coba kembali."
            }

        } catch (e: SecurityException) {
            locationText.text = "Izin lokasi belum diberikan."
        }
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(
            requestCode,
            permissions,
            grantResults
        )

        if (requestCode == notificationPermissionCode) {
            if (grantResults.isNotEmpty() &&
                grantResults[0] == PackageManager.PERMISSION_GRANTED
            ) {
                showNotification()
            } else {
                Toast.makeText(
                    this,
                    "Izin notifikasi tidak diberikan",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        if (requestCode == locationPermissionCode) {
            if (grantResults.any {
                    it == PackageManager.PERMISSION_GRANTED
                }) {
                showLocation()
            } else {
                locationText.text = "Izin lokasi tidak diberikan."
            }
        }
    }
}
