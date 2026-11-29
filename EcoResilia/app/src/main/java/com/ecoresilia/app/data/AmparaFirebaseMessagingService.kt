package com.ecoresilia.app.data

import android.Manifest
import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.pm.PackageManager
import android.os.Build
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage

class AmparaFirebaseMessagingService : FirebaseMessagingService() {

    override fun onMessageReceived(message: RemoteMessage) {

        val notice = EmergencyNoticeParser.parse(
            messageId = message.messageId,
            data = message.data,
            notificationTitle = message.notification?.title,
            notificationBody = message.notification?.body,
            receivedAt = System.currentTimeMillis()
        ) ?: return

        FirebaseNoticeInbox.save(this, notice)
        showLocalNotification(notice)
    }

    private fun showLocalNotification(
        notice: EmergencyNotice
    ) {
        if (
            Build.VERSION.SDK_INT >= 33 &&
            checkSelfPermission(
                Manifest.permission.POST_NOTIFICATIONS
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            return
        }

        val manager = getSystemService(
            NotificationManager::class.java
        ) ?: return

        val channelId = "ampara_received_notices"

        manager.createNotificationChannel(
            NotificationChannel(
                channelId,
                "Avisos recibidos por AMPARA",
                NotificationManager.IMPORTANCE_DEFAULT
            )
        )

        val intent = packageManager
            .getLaunchIntentForPackage(packageName)
            ?: return

        val pendingIntent = PendingIntent.getActivity(
            this,
            notice.id.hashCode(),
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or
                PendingIntent.FLAG_IMMUTABLE
        )

        val notification = Notification.Builder(
            this,
            channelId
        )
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle(notice.title)
            .setContentText(notice.description)
            .setStyle(
                Notification.BigTextStyle()
                    .bigText(notice.description)
            )
            .setAutoCancel(true)
            .setContentIntent(pendingIntent)
            .build()

        manager.notify(
            notice.id.hashCode(),
            notification
        )
    }
}