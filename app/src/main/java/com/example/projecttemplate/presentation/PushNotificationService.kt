package com.example.projecttemplate.presentation

import android.Manifest
import android.annotation.SuppressLint
import android.content.pm.PackageManager
import android.os.Build
import android.util.Log
import androidx.annotation.DrawableRes
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import com.example.projecttemplate.R
import com.example.projecttemplate.presentation.notification.NotificationConstants
import com.example.projecttemplate.presentation.notification.NotificationConstants.BODY
import com.example.projecttemplate.presentation.notification.NotificationConstants.NOTIFICATION_STATUS
import com.example.projecttemplate.presentation.notification.NotificationConstants.TITLE
import com.example.projecttemplate.presentation.notification.NotificationConstants.PUSH_TYPE
import com.example.projecttemplate.presentation.notification.NotificationHandler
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
        var channelId = ""

        val pushType = message.data[PUSH_TYPE].orEmpty()
        val title = message.data[TITLE].orEmpty()
        val body = message.data[BODY].orEmpty()
        val notificationStatus = message.data[NOTIFICATION_STATUS].orEmpty()

        if(notificationStatus == "IMPORTANT"){
            channelId = NotificationConstants.CHANNEL_IMPORTANT_ID
            showImportantNotification(pushType = pushType, title = title, body = body, channelId = channelId)
        }else{
            channelId = NotificationConstants.CHANNEL_FCM_ID
            showNotification(pushType = pushType, title = title, body = body, channelId = channelId)
        }
    }

    @SuppressLint("MissingPermission")
    private fun sendNotification(
        pushType: String,
        title: String,
        body: String,
        channelId: String,
        @DrawableRes iconRes: Int
    ) {
        if (!isNotificationPermissionGranted()) return

        val pendingIntent = notificationHandler.getPendingIntent(pushType)

        val notification = NotificationCompat.Builder(this, channelId)
            .setSmallIcon(iconRes)
            .setContentTitle(title)
            .setContentText(body)
            .setContentIntent(pendingIntent)
            .setAutoCancel(true)
            .build()

        NotificationManagerCompat.from(this)
            .notify(System.currentTimeMillis().toInt(), notification)
    }


    private fun showNotification(pushType: String, title: String, body: String, channelId: String) {
        sendNotification(pushType, title, body, channelId, R.drawable.ic_mail)
    }

    private fun showImportantNotification(pushType: String, title: String, body: String, channelId: String) {
        sendNotification(pushType, title, body, channelId, R.drawable.ic_important_notification)
    }
    private fun isNotificationPermissionGranted(): Boolean {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.POST_NOTIFICATIONS
            ) == PackageManager.PERMISSION_GRANTED
        } else {
            true
        }
    }
}