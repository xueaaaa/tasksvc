package com.xueaaaa.tasksvc.notifications

import android.app.NotificationManager
import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import androidx.core.app.NotificationCompat
import com.xueaaaa.tasksvc.MainActivity
import com.xueaaaa.tasksvc.R
import com.xueaaaa.tasksvc.domain.repository.settings.SettingsRepository
import com.xueaaaa.tasksvc.domain.repository.task.TaskRepository
import com.xueaaaa.tasksvc.notifications.NotificationScheduler.Companion.MORNING_REQUEST_CODE
import com.xueaaaa.tasksvc.ui.navigation.Screens
import dagger.hilt.EntryPoint
import dagger.hilt.InstallIn
import dagger.hilt.android.EntryPointAccessors
import dagger.hilt.components.SingletonComponent
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import java.time.LocalDate

class AlarmReceiver: BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val entryPoint = EntryPointAccessors.fromApplication(
            context.applicationContext,
            AlarmReceiverEntryPoint::class.java
        )
        val repo = entryPoint.repository()
        val scheduler = entryPoint.scheduler()
        val taskRepo = entryPoint.taskRepository()

        val requestCode = intent.getIntExtra("request_code", -1)

        val intent = Intent(context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            putExtra("destination", Screens.OVERVIEW.name)
        }

        val count = runBlocking {
            val tasks = taskRepo.getAll().first()
            val tasksCount = tasks.count { task -> task.deadlineDate.toLocalDate() == LocalDate.now() && !task.completed }
            val subtasksCount = tasks.sumOf { task -> task.subtasks.count { it.deadlineDate.toLocalDate() == LocalDate.now() && !it.completed } }
            tasksCount + subtasksCount
        }

        val pendingIntent = PendingIntent.getActivity(
            context,
            requestCode,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val notification = NotificationCompat.Builder(context, NotificationScheduler.CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_launcher_foreground)
            .setContentTitle(
                if (requestCode == MORNING_REQUEST_CODE)
                    context.getString(R.string.morning_notification_title, count)
                else context.getString(R.string.evening_notification_title, count)
            )
            .setContentText(context.getString(R.string.notification_text))
            .setContentIntent(pendingIntent)
            .setAutoCancel(true)
            .build()

        context.getSystemService(NotificationManager::class.java).notify(requestCode, notification)

        val settings = runBlocking { repo.settingsFlow.first() }
        scheduler.schedule(settings)
    }

    @EntryPoint
    @InstallIn(SingletonComponent::class)
    interface AlarmReceiverEntryPoint {
        fun repository(): SettingsRepository
        fun scheduler(): NotificationScheduler
        fun taskRepository(): TaskRepository
    }
}