package com.freshguard.app

import android.app.Application
import com.freshguard.app.extension.NotificationHelper

/**
 * Application class
 * Used for initializing global components
 */
class FreshGuardApplication : Application() {

    override fun onCreate() {
        super.onCreate()

        // Create notification channel
        NotificationHelper.createNotificationChannel(this)

        // TODO: Initialize Firebase
        // FirebaseApp.initializeApp(this)
    }
}
