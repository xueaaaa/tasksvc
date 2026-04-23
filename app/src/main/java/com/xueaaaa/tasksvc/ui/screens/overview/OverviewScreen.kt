package com.xueaaaa.tasksvc.ui.screens.overview

import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.SearchBar
import androidx.compose.material3.SearchBarDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.xueaaaa.tasksvc.R
import com.xueaaaa.tasksvc.ui.components.subtasks.SubtaskCard
import com.xueaaaa.tasksvc.ui.components.tasks.TaskCard
import com.xueaaaa.tasksvc.ui.components.tasks.ViewTaskSheet

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OverviewScreen(
    viewModel: OverviewViewModel = hiltViewModel()
) {
    val uiState = viewModel.uiState.collectAsStateWithLifecycle()
    var viewTaskSheet by remember { mutableStateOf(false) }
    var selectedTaskId by remember { mutableStateOf(0) }
    val selectedTask = uiState.value.tasks.find { it.id == selectedTaskId }

    val permissionLauncher =
        rememberLauncherForActivityResult(
            contract = ActivityResultContracts.RequestPermission()
        ) { }

    LaunchedEffect(Unit) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            permissionLauncher.launch(android.Manifest.permission.POST_NOTIFICATIONS)
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier
            .fillMaxSize()
            .padding(8.dp)
        ) {
            if(viewTaskSheet) {
                ModalBottomSheet(
                    onDismissRequest = { viewTaskSheet = false },
                    sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
                ) {
                    ViewTaskSheet(
                        task = selectedTask!!,
                        onSubtaskCheckedChange = { viewModel.changeSubtaskCompletedStatus(it) },
                        onSubtaskRemoveButtonClick = { viewModel.removeSubtask(it) },
                        onClose = { viewTaskSheet = false }
                    )
                }
            }

            LazyColumn(modifier = Modifier.fillMaxWidth()) {
                item {
                    Text(
                        text = stringResource(R.string.today),
                        style = MaterialTheme.typography.displaySmall,
                        color = MaterialTheme.colorScheme.primary,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    val tasksCount = uiState.value.todayTasks.count()
                    val subtasksCount = uiState.value.todaySubtasks.count()
                    val completedTasksCount = uiState.value.todayTasks.count { it.completed }
                    val completedSubtasksCount = uiState.value.todaySubtasks.count { it.completed }
                    LinearProgressIndicator(
                        progress = {
                            if (tasksCount + subtasksCount > 0)
                                ((completedTasksCount + completedSubtasksCount) / (tasksCount + subtasksCount).toFloat()).coerceIn(
                                    0f,
                                    1f
                                )
                            else 1f
                        },
                        modifier = Modifier.fillMaxWidth()
                    )

                    Text(
                        text = (completedTasksCount + completedSubtasksCount).toString() + " / " + (tasksCount + subtasksCount).toString(),
                        style = MaterialTheme.typography.labelMedium,
                        textAlign = TextAlign.End,
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(16.dp))
                }

                if (uiState.value.todayTasks.count() + uiState.value.todaySubtasks.count() > 0) {
                    items(uiState.value.todayTasks) {
                        TaskCard(
                            task = it,
                            onViewTask = {
                                selectedTaskId = it.id
                                viewTaskSheet = true
                            },
                            onCheckedChange = { _ -> viewModel.changeTaskCompletedStatus(it) },
                            onRemoveButtonClick = { viewModel.removeTask(it) }
                        )
                    }

                    items(uiState.value.todaySubtasks) {
                        SubtaskCard(
                            subtask = it,
                            onViewSubtask = { },
                            onCheckedChange = { _ -> viewModel.changeSubtaskCompletedStatus(it) },
                            onRemoveButtonClick = { viewModel.removeSubtask(it) }
                        )
                    }
                }
                else {
                    item {
                        Text(
                            text = stringResource(R.string.no_today_tasks_placeholder),
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }

                item {
                    Spacer(modifier = Modifier.height(24.dp))
                    HorizontalDivider()
                    Spacer(modifier = Modifier.height(24.dp))

                    Text(
                        text = stringResource(R.string.tasks),
                        style = MaterialTheme.typography.displaySmall,
                        color = MaterialTheme.colorScheme.primary,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    SearchBar(
                        inputField = @Composable {
                            SearchBarDefaults.InputField(
                                leadingIcon = {
                                    Icon(
                                        imageVector = Icons.Filled.Search,
                                        contentDescription = null
                                    )
                                },
                                placeholder = { Text(text = stringResource(R.string.write_task_title)) },
                                query = uiState.value.searchInput,
                                onQueryChange = { viewModel.onSearchInputChange(it) },
                                onSearch = { viewModel.search() },
                                expanded = false,
                                onExpandedChange = {}
                            )
                        },
                        expanded = false,
                        onExpandedChange = {},
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(8.dp, 0.dp, 8.dp, 12.dp)
                    ) { }
                }

                if (uiState.value.tasks.count() > 0) {
                    items(uiState.value.tasks) {
                        TaskCard(
                            task = it,
                            onViewTask = {
                                selectedTaskId = it.id
                                viewTaskSheet = true
                            },
                            onCheckedChange = { _ -> viewModel.changeTaskCompletedStatus(it) },
                            onRemoveButtonClick = { viewModel.removeTask(it) }
                        )
                    }
                }
                else {
                    item {
                        Text(
                            text = stringResource(R.string.no_tasks_placeholder),
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            }
        }
    }
}