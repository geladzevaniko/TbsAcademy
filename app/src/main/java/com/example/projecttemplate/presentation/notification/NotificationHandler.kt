package com.example.projecttemplate.presentation.notification

import android.app.PendingIntent
import android.content.Context
import androidx.navigation.NavDeepLinkBuilder
import com.example.projecttemplate.R
import com.example.projecttemplate.presentation.MainActivity
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

class NotificationHandler @Inject constructor(
    @ApplicationContext private val context: Context
) {
    fun getPendingIntent(pushType: String): PendingIntent {
        val navBuilder = NavDeepLinkBuilder(context)
            .setGraph(R.navigation.nav_graph)
            .setComponentName(MainActivity::class.java)

        val destination = when (pushType) {
            NotificationConstants.PROFILE -> R.id.loggedUserFragment
            NotificationConstants.LOCAL_USER -> R.id.localProfileFragment
            else -> R.id.splashFragment
        }

        return navBuilder
            .setDestination(destination)
            .createPendingIntent()
    }
}