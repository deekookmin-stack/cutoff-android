package com.cutoff.app

import android.content.Context
import android.content.SharedPreferences

object Jump {
    private lateinit var prefs: SharedPreferences

    fun init(ctx: Context) {
        if (!::prefs.isInitialized) {
            prefs = ctx.applicationContext.getSharedPreferences("cutoff", Context.MODE_PRIVATE)
        }
    }

    var enabled: Boolean
        get() = prefs.getBoolean("jump_on", false)
        set(v) { prefs.edit().putBoolean("jump_on", v).apply() }

    // Seconds left on the song after the jump
    var gap: Int
        get() = prefs.getInt("jump_gap", 5)
        set(v) { prefs.edit().putInt("jump_gap", v).apply() }
}
