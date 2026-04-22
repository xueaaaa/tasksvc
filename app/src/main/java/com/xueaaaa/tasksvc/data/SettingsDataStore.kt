package com.xueaaaa.tasksvc.data

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore

val Context.dataStore by preferencesDataStore(name = "settings")

object SettingsKeys {
    val DARK_MODE = booleanPreferencesKey("dark_mode")
    val MORNING_NOTIFICATIONS = booleanPreferencesKey("morning_notifications")
    val MORNING_NOTIFICATIONS_TIME = stringPreferencesKey("morning_notifications_time")
    val EVENING_NOTIFICATIONS = booleanPreferencesKey("evening_notifications")
    val EVENING_NOTIFICATIONS_TIME = stringPreferencesKey("evening_notifications_time")
}