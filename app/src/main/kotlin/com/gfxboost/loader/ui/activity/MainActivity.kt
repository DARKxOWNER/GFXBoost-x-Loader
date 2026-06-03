package com.gfxboost.loader.ui.activity

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.gfxboost.loader.R
import com.gfxboost.loader.service.GameDetectionService
import com.gfxboost.loader.service.OverlayService
import com.gfxboost.loader.utils.SessionManager

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        val sessionManager = SessionManager(this)
        val welcomeText = findViewById<TextView>(R.id.welcome_text)
        val startBtn = findViewById<Button>(R.id.start_boost_button)
        val stopBtn = findViewById<Button>(R.id.stop_boost_button)
        val logoutBtn = findViewById<Button>(R.id.logout_button)

        welcomeText.text = "Welcome, ${sessionManager.getUsername()}!"

        startBtn.setOnClickListener {
            Toast.makeText(this, "Boost Started!", Toast.LENGTH_SHORT).show()
            startService(Intent(this, GameDetectionService::class.java))
            startService(Intent(this, OverlayService::class.java))
        }

        stopBtn.setOnClickListener {
            Toast.makeText(this, "Boost Stopped!", Toast.LENGTH_SHORT).show()
            stopService(Intent(this, GameDetectionService::class.java))
            stopService(Intent(this, OverlayService::class.java))
        }

        logoutBtn.setOnClickListener {
            sessionManager.clearSession()
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }
    }
}
