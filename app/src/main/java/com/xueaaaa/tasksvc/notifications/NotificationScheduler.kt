package com.xueaaaa.tasksvc.notifications

import android.Manifest
import android.app.AlarmManager
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import androidx.annotation.RequiresPermission
import com.xueaaaa.tasksvc.domain.repository.settings.SettingsState
import dagger.hilt.android.qualifiers.ApplicationContext
import java.util.Calendar
import javax.inject.Inject

class NotificationScheduler @Inject constructor(
    @ApplicationContext private val context: Context
) {

    companion object {
        const val MORNING_REQUEST_CODE = 1001
        const val EVENING_REQUEST_CODE = 1002
        const val CHANNEL_ID = "reminders"
    }

    private val alarmManager = context.getSystemService(AlarmManager::class.java)

    @RequiresPermission(Manifest.permission.SCHEDULE_EXACT_ALARM)
    fun schedule(settings: SettingsState) {
        createChannel()

        if (settings.morningNotifications)
            scheduleAlarm(
                MORNING_REQUEST_CODE,
                settings.morningNotificationsTime.hour,
                settings.morningNotificationsTime.minute
            )
        else
            cancel(MORNING_REQUEST_CODE)

        if (settings.eveningNotifications)
            scheduleAlarm(
                EVENING_REQUEST_CODE,
                settings.eveningNotificationsTime.hour,
                settings.eveningNotificationsTime.minute
            )
        else
            cancel(EVENING_REQUEST_CODE)
    }

    @RequiresPermission(Manifest.permission.SCHEDULE_EXACT_ALARM)
    private fun scheduleAlarm(requestCode: Int, hour: Int, minute: Int) {
        val pendingIntent = makePendingIntent(requestCode)

        val triggerAt = Calendar.getInstance().apply {
            set(Calendar.HOUR_OF_DAY, hour)
            set(Calendar.MINUTE, minute)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
            if (before(Calendar.getInstance())) add(Calendar.DAY_OF_YEAR, 1)
        }.timeInMillis

        alarmManager.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, triggerAt, pendingIntent)
    }

    fun cancel(requestCode: Int) {
        alarmManager.cancel(makePendingIntent(requestCode))
    }

    private fun makePendingIntent(requestCode: Int) = PendingIntent.getBroadcast(
        context,
        requestCode,
        Intent(context, AlarmReceiver::class.java).putExtra("request_code", requestCode),
        PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
    )

    private fun createChannel() {
        val channel =
            NotificationChannel(CHANNEL_ID, "tasksvc", NotificationManager.IMPORTANCE_HIGH)
        context.getSystemService(NotificationManager::class.java).createNotificationChannel(channel)
    }
}