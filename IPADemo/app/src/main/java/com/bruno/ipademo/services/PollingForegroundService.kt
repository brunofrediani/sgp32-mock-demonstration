package com.bruno.ipademo.services

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.Service
import android.content.Intent
import android.content.pm.ServiceInfo
import android.os.IBinder

class PollingForegroundService: Service() {

    override fun onBind(p0: Intent?): IBinder? = null

    override fun onCreate() {
        super.onCreate()

        val channel =
            NotificationChannel(
                "polling",
                "Polling",
                NotificationManager.IMPORTANCE_LOW
            )

        val manager = getSystemService(NotificationManager::class.java)

        manager.createNotificationChannel(channel)

        val notification = Notification.Builder(
            this,
            "polling"
        )
            .setContentTitle("SGP.32 Mock")
            .setContentText("Polling eIM")
            .build()

        startForeground(
            1,
            notification,
            ServiceInfo.FOREGROUND_SERVICE_TYPE_DATA_SYNC
        )
    }
}
