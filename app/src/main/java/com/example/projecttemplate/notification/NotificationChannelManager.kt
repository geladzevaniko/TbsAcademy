package com.example.projecttemplate.notification

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build

object NotificationChannelManager {

    fun createChannels(context: Context) {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) return

        val fcmChannel = NotificationChannel(
            NotificationConstants.CHANNEL_FCM_ID,
            NotificationConstants.CHANNEL_FCM_NAME,
            NotificationManager.IMPORTANCE_HIGH
        ).apply {
            description = "Notifications from server"
            enableLights(true)
            enableVibration(true)
        }

        val allowSoundChannel = NotificationChannel(
            NotificationConstants.CHANNEL_IMPORTANT_ID,
            NotificationConstants.CHANNEL_IMPORTANT_NAME,
            NotificationManager.IMPORTANCE_DEFAULT
        ).apply {
            description = "Important notifications"
            enableLights(true)
            enableVibration(true)
        }

        val notificationManager =
            context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        notificationManager.createNotificationChannels(listOf(fcmChannel, allowSoundChannel))
    }
}
