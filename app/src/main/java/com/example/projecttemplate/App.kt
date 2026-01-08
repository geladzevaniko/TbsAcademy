package com.example.projecttemplate

import android.app.Application
import com.example.projecttemplate.presentation.notification.NotificationChannelManager
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class App : Application(){
    override fun onCreate() {
        super.onCreate()
        NotificationChannelManager.createChannels(this)
    }
}