package com.example.projecttemplate.presentation

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.util.Log
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import com.example.projecttemplate.R
import com.example.projecttemplate.notification.NotificationConstants
import com.example.projecttemplate.notification.NotificationConstants.BODY
import com.example.projecttemplate.notification.NotificationConstants.NOTIFICATION_STATUS
import com.example.projecttemplate.notification.NotificationConstants.TITLE
import com.example.projecttemplate.notification.NotificationConstants.PUSH_TYPE
import com.example.projecttemplate.notification.NotificationHandler
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class PushNotificationService: FirebaseMessagingService() {

    @Inject
    lateinit var notificationHandler : NotificationHandler

    override fun onNewToken(token: String) {
        super.onNewToken(token)
        Log.d("FCM_TOKEN", token)
    }

    override fun onMessageReceived(message: RemoteMessage) {
        Log.d("FCM_MESSAGE", "${message.data}")

        val pushType = message.data[PUSH_TYPE].orEmpty()
        val title = message.data[TITLE].orEmpty()
        val body = message.data[BODY].orEmpty()
        val notificationStatus = message.data[NOTIFICATION_STATUS].orEmpty()

        val channelId = if(notificationStatus == "IMPORTANT"){
            NotificationConstants.CHANNEL_IMPORTANT_ID
        }else{
            NotificationConstants.CHANNEL_FCM_ID
        }

        showNotification(pushType = pushType, title = title, body = body, channelId = channelId)

    }

    private fun showNotification(pushType: String, title: String, body: String, channelId: String) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            val permissionGranted = ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.POST_NOTIFICATIONS
            ) == PackageManager.PERMISSION_GRANTED

            if (!permissionGranted) {
                return
            }
        }

        val pendingIntent = notificationHandler.getPendingIntent(pushType)

        val notification = NotificationCompat.Builder(this, channelId)
            .setSmallIcon(R.drawable.ic_mail)
            .setContentTitle(title)
            .setContentText(body)
            .setContentIntent(pendingIntent)
            .setAutoCancel(true)
            .build()

        NotificationManagerCompat
            .from(this)
            .notify(System.currentTimeMillis().toInt(), notification)
    }
}