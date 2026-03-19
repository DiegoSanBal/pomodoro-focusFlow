package com.focusflow.app.util

import android.app.Service
import android.content.Intent
import android.os.IBinder
import androidx.core.app.ServiceCompat
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

/**
 * Foreground service for running the timer in the background
 * Ensures the timer continues even when the app is not in the foreground
 */
@AndroidEntryPoint
class TimerService : Service() {

    @Inject
    lateinit var notificationHelper: NotificationHelper

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        when (intent?.action) {
            NotificationHelper.ACTION_STOP -> {
                stopForeground(STOP_FOREGROUND_REMOVE)
                stopSelf()
            }
        }
        return START_NOT_STICKY
    }

    fun startForegroundTimer(title: String, content: String) {
        val notification = notificationHelper.createTimerNotification(
            title = title,
            content = content
        )
        startForeground(NotificationHelper.NOTIFICATION_ID, notification)
    }

    fun updateNotification(title: String, content: String) {
        val notification = notificationHelper.createTimerNotification(
            title = title,
            content = content
        )
        notificationHelper.showTimerNotification(NotificationHelper.NOTIFICATION_ID, notification)
    }

    override fun onDestroy() {
        notificationHelper.cancelNotification(NotificationHelper.NOTIFICATION_ID)
        super.onDestroy()
    }
}
