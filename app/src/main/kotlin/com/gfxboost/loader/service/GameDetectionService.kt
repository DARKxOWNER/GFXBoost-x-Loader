package com.gfxboost.loader.service

import android.app.ActivityManager
import android.app.Service
import android.content.Intent
import android.os.IBinder
import android.util.Log

class GameDetectionService : Service() {
    private val TAG = "GameDetectionService"
    private var isRunning = false

    private val supportedGames = listOf(
        "com.tencent.ig", "com.pubg.imobile", "com.krafton.bgiresource",
        "com.activision.callofduty.shooter", "com.garena.game.codm",
        "com.mobile.legends", "com.supercell.clashofclans",
        "com.supercell.clashroyale", "com.supercell.brawlstars",
        "com.dts.freefireth", "com.epicgames.fortnite"
    )

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        isRunning = true
        startGameDetection()
        return START_STICKY
    }

    private fun startGameDetection() {
        Thread {
            while (isRunning) {
                try {
                    val activityManager = getSystemService(ACTIVITY_SERVICE) as ActivityManager
                    val tasks = activityManager.runningAppProcesses
                    tasks?.forEach { task ->
                        if (supportedGames.any { task.processName.contains(it) }) {
                            Log.d(TAG, "Game detected: ${task.processName}")
                        }
                    }
                    Thread.sleep(2000)
                } catch (e: Exception) {
                    Log.e(TAG, "Error", e)
                }
            }
        }.start()
    }

    override fun onDestroy() {
        super.onDestroy()
        isRunning = false
    }
}
