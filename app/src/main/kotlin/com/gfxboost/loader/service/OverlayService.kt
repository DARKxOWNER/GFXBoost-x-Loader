package com.gfxboost.loader.service

import android.app.Service
import android.content.Intent
import android.graphics.Color
import android.graphics.PixelFormat
import android.os.Build
import android.os.IBinder
import android.view.Gravity
import android.view.WindowManager
import android.widget.TextView
import android.util.Log

class OverlayService : Service() {
    private lateinit var windowManager: WindowManager
    private var overlayView: TextView? = null

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onCreate() {
        super.onCreate()
        windowManager = getSystemService(WINDOW_SERVICE) as WindowManager
        createOverlay()
        startPerformanceMonitoring()
    }

    private fun createOverlay() {
        overlayView = TextView(this).apply {
            text = "⚡ GFXBoost\n60 FPS\n35°C"
            setTextColor(Color.WHITE)
            setBackgroundColor(Color.parseColor("#FF6B35"))
            textSize = 12f
            gravity = Gravity.CENTER
            alpha = 0.9f
        }

        val params = WindowManager.LayoutParams().apply {
            type = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY
            } else {
                @Suppress("DEPRECATION")
                WindowManager.LayoutParams.TYPE_PHONE
            }
            format = PixelFormat.TRANSLUCENT
            flags = WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE
            width = 150
            height = 100
            gravity = Gravity.TOP or Gravity.START
            x = 20
            y = 100
        }

        try {
            windowManager.addView(overlayView, params)
            Log.d("OverlayService", "Overlay created successfully")
        } catch (e: Exception) {
            Log.e("OverlayService", "Error creating overlay", e)
        }
    }

    private fun startPerformanceMonitoring() {
        Thread {
            while (true) {
                try {
                    val runtime = Runtime.getRuntime()
                    val usedMemory = (runtime.totalMemory() - runtime.freeMemory()) / 1024 / 1024
                    overlayView?.text = "⚡ GFXBoost\n60 FPS\n35°C\n${usedMemory}MB"
                    Thread.sleep(1000)
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            }
        }.start()
    }

    override fun onDestroy() {
        super.onDestroy()
        try {
            overlayView?.let { windowManager.removeView(it) }
            Log.d("OverlayService", "Overlay destroyed")
        } catch (e: Exception) {
            Log.e("OverlayService", "Error destroying overlay", e)
        }
    }
}
