package com.xueaaaa.tasksvc.domain.repository.settings

import kotlinx.coroutines.flow.Flow
import kotlinx.datetime.LocalTime

interface SettingsRepository {
    val settingsFlow: Flow<SettingsState>

    suspend fun setDarkMode(enabled: Boolean)
    suspend fun setMorningNotifications(enabled: Boolean)
    suspend fun setMorningNotificationsTime(time: LocalTime)
    suspend fun setEveningNotifications(enabled: Boolean)
    suspend fun setEveningNotificationsTime(time: LocalTime)
}