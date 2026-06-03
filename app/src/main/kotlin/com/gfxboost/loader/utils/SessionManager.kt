package com.gfxboost.loader.utils

import android.content.Context

class SessionManager(context: Context) {
    private val prefs = context.getSharedPreferences("GFXBoost_Session", Context.MODE_PRIVATE)

    fun saveUserSession(username: String, rememberMe: Boolean) {
        prefs.edit().apply {
            putString("username", username)
            putBoolean("is_logged_in", true)
            apply()
        }
    }

    fun isLoggedIn() = prefs.getBoolean("is_logged_in", false)
    fun getUsername() = prefs.getString("username", "User") ?: "User"
    fun clearSession() = prefs.edit().clear().apply()
}
