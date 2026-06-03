package com.gfxboost.loader.service

import android.app.Service
import android.content.Intent
import android.os.IBinder

class PerformanceOptimizationService : Service() {
    override fun onBind(intent: Intent?): IBinder? = null

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        Thread { Runtime.getRuntime().gc() }.start()
        return START_STICKY
    }
}
