package com.xueaaaa.tasksvc

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.xueaaaa.tasksvc.domain.repository.settings.SettingsRepository
import com.xueaaaa.tasksvc.domain.repository.settings.SettingsState
import com.xueaaaa.tasksvc.notifications.AlarmReceiver
import com.xueaaaa.tasksvc.ui.navigation.AppNavigation
import com.xueaaaa.tasksvc.ui.theme.TasksvcTheme
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity: AppCompatActivity() {
    @Inject
    lateinit var settingsRepo: SettingsRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        setContent {
            val settings by settingsRepo
                .settingsFlow
                .collectAsStateWithLifecycle(initialValue = SettingsState())

            TasksvcTheme(darkTheme = settings.darkMode) {
                Surface(modifier = Modifier.fillMaxSize()) {
                    AppNavigation(modifier = Modifier.fillMaxSize())
                }
            }
        }
    }
}