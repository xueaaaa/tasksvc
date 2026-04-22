package com.xueaaaa.tasksvc.domain.repository.settings

import kotlinx.datetime.LocalTime

data class SettingsState (
    val darkMode: Boolean = false,
    val morningNotifications: Boolean = false,
    val morningNotificationsTime: LocalTime = LocalTime(9, 0),
    val eveningNotifications: Boolean = false,
    val eveningNotificationsTime: LocalTime = LocalTime(21, 0)
)