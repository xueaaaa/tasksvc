package com.xueaaaa.tasksvc.data.repository.settings

import android.content.Context
import androidx.datastore.preferences.core.edit
import com.xueaaaa.tasksvc.data.SettingsKeys
import com.xueaaaa.tasksvc.data.dataStore
import com.xueaaaa.tasksvc.domain.repository.settings.SettingsRepository
import com.xueaaaa.tasksvc.domain.repository.settings.SettingsState
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.datetime.LocalTime
import javax.inject.Inject

class SettingsRepositoryImpl @Inject constructor(
    private val context: Context
) : SettingsRepository {
    private val dataStore = context.dataStore

    override val settingsFlow: Flow<SettingsState> =
        dataStore.data.map { set ->
            SettingsState(
                darkMode = set[SettingsKeys.DARK_MODE] ?: false,
                language = set[SettingsKeys.LANGUAGE] ?: "ru",
                morningNotifications = set[SettingsKeys.MORNING_NOTIFICATIONS] ?: false,
                morningNotificationsTime = LocalTime.parse(set[SettingsKeys.MORNING_NOTIFICATIONS_TIME] ?: "09:00"),
                eveningNotifications = set[SettingsKeys.EVENING_NOTIFICATIONS] ?: false,
                eveningNotificationsTime = LocalTime.parse(set[SettingsKeys.EVENING_NOTIFICATIONS_TIME] ?: "21:00")
                )
        }

    override suspend fun setDarkMode(enabled: Boolean) {
        dataStore.edit { it[SettingsKeys.DARK_MODE] = enabled }
    }

    override suspend fun setLanguage(language: String) {
        dataStore.edit { it[SettingsKeys.LANGUAGE] = language }
    }

    override suspend fun setMorningNotifications(enabled: Boolean) {
        dataStore.edit { it[SettingsKeys.MORNING_NOTIFICATIONS] = enabled }
    }

    override suspend fun setMorningNotificationsTime(time: LocalTime) {
        dataStore.edit { it[SettingsKeys.MORNING_NOTIFICATIONS_TIME] = time.toString() }
    }

    override suspend fun setEveningNotifications(enabled: Boolean) {
        dataStore.edit { it[SettingsKeys.EVENING_NOTIFICATIONS] = enabled }
    }

    override suspend fun setEveningNotificationsTime(time: LocalTime) {
       dataStore.edit { it[SettingsKeys.EVENING_NOTIFICATIONS_TIME] = time.toString() }
    }
}