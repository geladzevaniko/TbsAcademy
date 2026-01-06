package com.example.projecttemplate

import android.app.Application
import android.util.Log
import com.example.projecttemplate.notification.NotificationChannelManager
import com.google.android.gms.tasks.OnCompleteListener
import com.google.firebase.messaging.FirebaseMessaging
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class App : Application(){
    override fun onCreate() {
        super.onCreate()
        NotificationChannelManager.createChannels(this)
    }
}