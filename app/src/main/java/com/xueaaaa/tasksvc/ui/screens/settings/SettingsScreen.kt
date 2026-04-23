package com.xueaaaa.tasksvc.ui.screens.settings

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.rememberTimePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.xueaaaa.tasksvc.R
import com.xueaaaa.tasksvc.ui.components.TimeSelector
import kotlinx.datetime.LocalTime
import kotlinx.datetime.toJavaLocalTime

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    viewModel: SettingsViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    val morningTimeState = rememberTimePickerState(uiState.morningNotificationsTime.hour,
        uiState.morningNotificationsTime.minute)
    val eveningTimeState = rememberTimePickerState(uiState.eveningNotificationsTime.hour,
        uiState.eveningNotificationsTime.minute)

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(
                    text = stringResource(R.string.settings),
                    style = MaterialTheme.typography.displaySmall,
                    color = MaterialTheme.colorScheme.primary,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = stringResource(R.string.dark_mode),
                        modifier = Modifier.align(Alignment.CenterVertically)
                    )

                    Checkbox(
                        checked = uiState.darkMode,
                        onCheckedChange = { viewModel.onChangeDarkMode(it) }
                    )
                }

                HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp))

                Row(
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = stringResource(R.string.morning_notifications),
                        modifier = Modifier.align(Alignment.CenterVertically)
                    )

                    Checkbox(
                        checked = uiState.morningNotifications,
                        onCheckedChange = { viewModel.onChangeMorningNotifications(it) }
                    )
                }

                HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp))

                Row(
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = stringResource(R.string.morning_notifications_time),
                        modifier = Modifier.align(Alignment.CenterVertically)
                    )

                    Spacer(modifier = Modifier.width(12.dp))

                    TimeSelector(
                        value = uiState.morningNotificationsTime.toJavaLocalTime(),
                        timePickerState = morningTimeState,
                        onConfirmButtonClick = {
                            viewModel.onChangeMorningNotificationsTime(
                                LocalTime.parse("${morningTimeState.hour}:${morningTimeState.minute}")
                            )
                        }
                    )
                }

                HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp))

                Row(
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = stringResource(R.string.evening_notifications),
                        modifier = Modifier.align(Alignment.CenterVertically)
                    )

                    Checkbox(
                        checked = uiState.eveningNotifications,
                        onCheckedChange = { viewModel.onChangeEveningNotifications(it) }
                    )
                }

                HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp))

                Row(
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = stringResource(R.string.evening_notifications_time),
                        modifier = Modifier.align(Alignment.CenterVertically)
                    )

                    Spacer(modifier = Modifier.width(12.dp))

                    TimeSelector(
                        value = uiState.eveningNotificationsTime.toJavaLocalTime(),
                        timePickerState = eveningTimeState,
                        onConfirmButtonClick = {
                            viewModel.onChangeEveningNotificationsTime(
                                LocalTime.parse("${morningTimeState.hour}:${morningTimeState.minute}")
                            )
                        }
                    )
                }
            }

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.fillMaxWidth()
            ) {
                val version = LocalContext.current.packageManager
                    .getPackageInfo(LocalContext.current.packageName, 0).versionName!!
                val uriHandler = LocalUriHandler.current

                Button(onClick = { uriHandler.openUri("https://github.com/xueaaaa/tasksvc") }) {
                    Text("GitHub")
                }

                Text(
                    text = version,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}