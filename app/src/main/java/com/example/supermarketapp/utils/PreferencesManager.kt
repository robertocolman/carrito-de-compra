package com.example.supermarketapp.utils

import android.content.Context
import android.content.SharedPreferences

class PreferencesManager(context: Context) {
    private val prefs: SharedPreferences = context.getSharedPreferences("supermarket_prefs", Context.MODE_PRIVATE)

    companion object {
        private const val KEY_CURRENT_PROFILE_ID = "current_profile_id"
        private const val KEY_IS_FIRST_LAUNCH = "is_first_launch"
    }

    var currentProfileId: Long
        get() = prefs.getLong(KEY_CURRENT_PROFILE_ID, -1L)
        set(value) = prefs.edit().putLong(KEY_CURRENT_PROFILE_ID, value).apply()

    var isFirstLaunch: Boolean
        get() = prefs.getBoolean(KEY_IS_FIRST_LAUNCH, true)
        set(value) = prefs.edit().putBoolean(KEY_IS_FIRST_LAUNCH, value).apply()

    fun clearCurrentProfile() {
        prefs.edit().remove(KEY_CURRENT_PROFILE_ID).apply()
    }
}
