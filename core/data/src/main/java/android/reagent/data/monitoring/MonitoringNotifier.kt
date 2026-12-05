package android.reagent.data.monitoring

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import android.reagent.data.R
import android.reagent.domain.model.MonitoringState
import android.util.Log
import androidx.annotation.RequiresPermission
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MonitoringNotifier @Inject constructor(
    @param:ApplicationContext private val context: Context
) {

    private val notificationManager =
        NotificationManagerCompat.from(context)

    @RequiresPermission(Manifest.permission.POST_NOTIFICATIONS)
    fun notifyStateChanged(
        previous: MonitoringState,
        current: MonitoringState
    ) {
        if (previous == current) return

        when {
            current == MonitoringState.WHITE_LIST_ACTIVE ->
                notifyWhitelistActive()

            previous == MonitoringState.WHITE_LIST_ACTIVE &&
                    current == MonitoringState.UNRESTRICTED ->
                notifyWhitelistInactive()
        }
    }

    @RequiresPermission(Manifest.permission.POST_NOTIFICATIONS)
    private fun notifyWhitelistActive() {
        showNotification(
            title = R.string.whitelist_active_title,
            message = R.string.whitelist_active_message
        )
    }

    @RequiresPermission(Manifest.permission.POST_NOTIFICATIONS)
    private fun notifyWhitelistInactive() {
        showNotification(
            title = R.string.whitelist_inactive_title,
            message = R.string.whitelist_inactive_message
        )
    }

    @RequiresPermission(Manifest.permission.POST_NOTIFICATIONS)
    private fun showNotification(title: Int, message: Int) {
        if (!hasNotificationPermission()) {
            Log.w(TAG, "Notification permission is not granted")
            return
        }

        if (!notificationManager.areNotificationsEnabled()) {
            Log.w(TAG, "Application notifications are disabled")
            return
        }

        createChannel()

        val notification = NotificationCompat.Builder(
            context,
            CHANNEL_ID
        )
            .setSmallIcon(R.drawable.ic_monitoring)
            .setContentTitle(context.getString(title))
            .setContentText(context.getString(message))
            .setStyle(
                NotificationCompat.BigTextStyle()
                    .bigText(context.getString(message))
            )
            .setAutoCancel(true)
            .build()

        try {
            notificationManager.notify(NOTIFICATION_ID, notification)
            Log.d(TAG, "Notification submitted: ${context.getString(title)}")
        } catch (exception: SecurityException) {
            Log.e(TAG, "Unable to post notification", exception)
        }
    }

    private fun createChannel() {
        val channel = NotificationChannel(
            CHANNEL_ID,
            context.getString(R.string.monitoring_channel_name),
            NotificationManager.IMPORTANCE_HIGH
        ).apply {
            description = context.getString(
                R.string.monitoring_channel_description
            )
        }

        notificationManager.createNotificationChannel(channel)
    }

    private fun hasNotificationPermission(): Boolean =
        Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU ||
                ContextCompat.checkSelfPermission(
                    context,
                    Manifest.permission.POST_NOTIFICATIONS
                ) == PackageManager.PERMISSION_GRANTED

    private companion object {
        const val TAG = "MonitoringNotifier"
        const val CHANNEL_ID = "network_monitoring"
        const val NOTIFICATION_ID = 1001
    }
}