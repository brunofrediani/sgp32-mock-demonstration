package com.bruno.ipademo.storage

import android.content.Context
import androidx.core.content.edit

class PreferencesManager(
    context: Context
) {

    private val prefs = context.getSharedPreferences(
        "settings",
        Context.MODE_PRIVATE
    )

    fun saveNgrokUrl(url: String) {
        prefs.edit {
            putString("ngrok_url", url).apply()
        }
    }

    fun getNgrokUrl(): String {
        return prefs.getString(
            "ngrok_url",
            ""
        ) ?: ""
    }

    fun getWebSocketUrl(): String {
        val base = getNgrokUrl()

        return base
            .replace(
                "https://",
                "wss://"
            )
            .replace(
                "http://",
                "ws://"
            ) + "/ws"
    }
    fun savePollingHour(
        hour: Int
    ) {

        prefs.edit()
            .putInt(
                "polling_hour",
                hour
            )
            .apply()
    }

    fun getPollingHour(): Int {

        return prefs.getInt(
            "polling_hour",
            12
        )
    }

    fun savePollingMinute(
        minute: Int
    ) {

        prefs.edit()
            .putInt(
                "polling_minute",
                minute
            )
            .apply()
    }

    fun getPollingMinute(): Int {

        return prefs.getInt(
            "polling_minute",
            0
        )
    }

    fun savePollingTime(
        hour: Int,
        minute: Int
    ){
        prefs.edit()
            .putInt(
                "polling_hour",
                hour
            )
        prefs.edit()
            .putInt(
                "polling_minute",
                minute
            ).apply()
    }

    fun savePushEnabled( enabled: Boolean){
        prefs.edit()
            .putBoolean(
                "push_enabled",
                enabled
            ).apply()
    }

    fun isPushEnabled(): Boolean {
        return prefs.getBoolean(
            "push_enabled",
            true
        )
    }
}
