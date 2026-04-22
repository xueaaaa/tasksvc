package com.xueaaaa.tasksvc.notifications

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.xueaaaa.tasksvc.domain.repository.settings.SettingsRepository
import dagger.hilt.EntryPoint
import dagger.hilt.InstallIn
import dagger.hilt.android.EntryPointAccessors
import dagger.hilt.components.SingletonComponent
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking

class BootReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val entryPoint = EntryPointAccessors.fromApplication(
            context.applicationContext,
            BootReceiverEntryPoint::class.java
        )
        val repo = entryPoint.repository()
        val scheduler = entryPoint.scheduler()

        val settings = runBlocking { repo.settingsFlow.first() }
        NotificationScheduler(context).schedule(settings)
    }

    @EntryPoint
    @InstallIn(SingletonComponent::class)
    interface BootReceiverEntryPoint {
        fun repository(): SettingsRepository
        fun scheduler(): NotificationScheduler
    }
}