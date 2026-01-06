package com.example.projecttemplate.notification

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.media.AudioAttributes
import android.media.RingtoneManager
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
            setSound(null, null)
            enableLights(true)
            enableVibration(true)
        }

        val allowSoundChannel = NotificationChannel(
            NotificationConstants.CHANNEL_SOUND_ID,
            NotificationConstants.CHANNEL_SOUND_NAME,
            NotificationManager.IMPORTANCE_DEFAULT
        ).apply {
            description = "Notifications with sound"
            val soundUri = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION)
            setSound(
                soundUri,
                AudioAttributes.Builder()
                    .setUsage(AudioAttributes.USAGE_NOTIFICATION)
                    .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                    .build()
            )
            enableLights(true)
            enableVibration(true)
        }

        val notificationManager =
            context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        notificationManager.createNotificationChannels(listOf(fcmChannel, allowSoundChannel))
    }
}
