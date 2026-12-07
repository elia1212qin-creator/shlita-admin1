package elia.shlita.admin

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.Service
import android.content.Intent
import android.content.pm.ServiceInfo
import android.os.Build
import android.os.IBinder
import androidx.core.app.NotificationCompat

class AdminKeepAliveService : Service() {

    override fun onCreate() {
        super.onCreate()
        startBanner()
    }

    private fun startBanner() {
        val channelId = "shlita_admin_channel"
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val ch = NotificationChannel(
                channelId,
                "שירות ניהול SHLITA",
                NotificationManager.IMPORTANCE_LOW
            )
            getSystemService(NotificationManager::class.java)?.createNotificationChannel(ch)
        }

        val notif = NotificationCompat.Builder(this, channelId)
            .setContentTitle("SHLITA ניהול פעיל")
            .setContentText("ממשק הניהול זמין להתראות")
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setOngoing(true)
            .build()

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
            startForeground(202, notif, ServiceInfo.FOREGROUND_SERVICE_TYPE_DATA_SYNC)
        } else {
            startForeground(202, notif)
        }
    }

    override fun onBind(intent: Intent?): IBinder? = null
}
