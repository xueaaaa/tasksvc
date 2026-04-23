package com.xueaaaa.tasksvc.ui.screens.settings

import android.annotation.SuppressLint
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.xueaaaa.tasksvc.domain.repository.settings.SettingsRepository
import com.xueaaaa.tasksvc.domain.repository.settings.SettingsState
import com.xueaaaa.tasksvc.notifications.NotificationScheduler
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.datetime.LocalTime
import javax.inject.Inject

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val settingsRepository: SettingsRepository,
    private val scheduler: NotificationScheduler
) : ViewModel() {
    val uiState: StateFlow<SettingsState> =
        settingsRepository.settingsFlow
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5000),
                initialValue = SettingsState()
            )

    fun onChangeDarkMode(enabled: Boolean) {
        viewModelScope.launch {
            settingsRepository.setDarkMode(enabled)
        }
    }

    fun onChangeMorningNotifications(enabled: Boolean) {
        viewModelScope.launch {
            settingsRepository.setMorningNotifications(enabled)
            reschedule()
        }
    }

    fun onChangeMorningNotificationsTime(time: LocalTime) {
        viewModelScope.launch {
            settingsRepository.setMorningNotificationsTime(time)
            reschedule()
        }
    }

    fun onChangeEveningNotifications(enabled: Boolean) {
        viewModelScope.launch {
            settingsRepository.setEveningNotifications(enabled)
            reschedule()
        }
    }

    fun onChangeEveningNotificationsTime(time: LocalTime) {
        viewModelScope.launch {
            settingsRepository.setEveningNotificationsTime(time)
            reschedule()
        }
    }

    @SuppressLint("ScheduleExactAlarm")
    private suspend fun reschedule() {
        val settings = settingsRepository.settingsFlow.first()
        scheduler.schedule(settings)
    }
}