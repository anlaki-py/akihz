package akihz.anlaki.dev.presentation.notifications

import timber.log.Timber

import android.app.Notification
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import androidx.core.app.NotificationCompat
import akihz.anlaki.dev.R
import akihz.anlaki.dev.presentation.UpdateInstallActivity

/** Posts user-visible update completion and failure notifications. */
object UpdateNotification {
    private const val CHANNEL_ID = "app_updates"
    private const val READY_NOTIFICATION_ID = 2001
    private const val FAILURE_NOTIFICATION_ID = 2002

    /** Notifies the user that a verified APK is ready for installation. */
    fun showReady(context: Context, downloadId: Long, versionName: String) {
        createChannel(context)
        val pendingIntent = PendingIntent.getActivity(
            context,
            downloadId.hashCode(),
            UpdateInstallActivity.createIntent(context, downloadId),
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        val notification = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_notification)
            .setContentTitle("akiHz $versionName is ready")
            .setContentText("Tap to install the verified update")
            .setContentIntent(pendingIntent)
            .setAutoCancel(true)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .build()
        post(context, READY_NOTIFICATION_ID, notification)
    }

    /** Notifies the user that the downloaded update could not be verified. */
    fun showFailure(context: Context, message: String) {
        Timber.e("Update failed: %s", message)
        createChannel(context)
        val notification = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_notification)
            .setContentTitle("akiHz update failed")
            .setContentText(message)
            .setAutoCancel(true)
            .build()
        post(context, FAILURE_NOTIFICATION_ID, notification)
    }

    /** Removes the ready notification once installation begins. */
    fun cancelReady(context: Context) {
        context.getSystemService(NotificationManager::class.java)
            .cancel(READY_NOTIFICATION_ID)
    }

    private fun post(context: Context, id: Int, notification: Notification) {
        try {
            context.getSystemService(NotificationManager::class.java).notify(id, notification)
        } catch (error: SecurityException) {
            Timber.w(error, "Android blocked the update notification")
        }
    }

    private fun createChannel(context: Context) {
        NotificationChannels.ensure(
            context,
            CHANNEL_ID,
            "App updates",
            "Notifies when an akiHz update is ready to install",
            NotificationManager.IMPORTANCE_HIGH
        )
    }
}
