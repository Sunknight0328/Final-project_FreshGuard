package com.freshguard.app.extension

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import com.freshguard.app.R
import com.freshguard.app.data.model.Ingredient

/**
 * Notification management utility class (Reserved)
 * Used for sending ingredient expiry reminder notifications
 * Can integrate Firebase In-App Messaging for popup reminders
 */
object NotificationHelper {

    private const val CHANNEL_ID = "freshguard_reminders"
    private const val CHANNEL_NAME = "Ingredient Reminders"
    private const val CHANNEL_DESCRIPTION = "Notifications for expiring ingredients"

    /**
     * Create notification channel (Android 8.0+)
     */
    fun createNotificationChannel(context: Context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                CHANNEL_ID,
                CHANNEL_NAME,
                NotificationManager.IMPORTANCE_DEFAULT
            ).apply {
                description = CHANNEL_DESCRIPTION
            }

            val notificationManager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            notificationManager.createNotificationChannel(channel)
        }
    }

    /**
     * Send expiry reminder notification
     */
    fun sendExpiryNotification(context: Context, ingredient: Ingredient) {
        val notificationManager = NotificationManagerCompat.from(context)

        val notification = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_notification) // Need to add icon resource
            .setContentTitle("Ingredient Expiring Soon")
            .setContentText("${ingredient.name} will expire in ${ingredient.getDaysUntilExpiry()} days")
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setAutoCancel(true)
            .build()

        notificationManager.notify(ingredient.id.toInt(), notification)
    }

    /**
     * Send batch expiry reminders
     */
    fun sendBatchExpiryNotifications(context: Context, ingredients: List<Ingredient>) {
        ingredients.forEach { ingredient ->
            if (ingredient.isExpiringSoon() && !ingredient.isExpired()) {
                sendExpiryNotification(context, ingredient)
            }
        }
    }

    /**
     * Reserved: Use Firebase In-App Messaging to show popup reminder
     */
    fun showInAppMessage(context: Context, ingredient: Ingredient) {
        // TODO: Integrate Firebase In-App Messaging
        // FirebaseInAppMessaging.getInstance()
        //     .triggerEvent("ingredient_expiring")
    }
}
