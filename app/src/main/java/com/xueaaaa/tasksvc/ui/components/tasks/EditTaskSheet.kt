package com.xueaaaa.tasksvc.ui.components.tasks

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.outlined.Warning
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.material3.rememberTimePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.xueaaaa.tasksvc.R
import com.xueaaaa.tasksvc.domain.model.subtask.Subtask
import com.xueaaaa.tasksvc.domain.model.task.Task
import com.xueaaaa.tasksvc.ui.components.DateSelector
import com.xueaaaa.tasksvc.ui.components.TimeSelector
import com.xueaaaa.tasksvc.ui.components.TwoButtonsPanel
import com.xueaaaa.tasksvc.ui.components.WeightDropdownSelector
import com.xueaaaa.tasksvc.ui.components.subtasks.AddSubtaskSheet
import java.time.ZoneId

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditTaskSheet(
    task: Task,
    onClose: () -> Unit,
    viewModel: EditTaskSheetViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    var subjectsDropdownExpanded by remember { mutableStateOf(false) }
    var weightDropdownExpanded by remember { mutableStateOf(false) }
    var addSubtaskSheet by remember { mutableStateOf(false) }
    var deleteSubtaskAlertOpened by remember { mutableStateOf(false) }
    var selectedSubtask by remember { mutableStateOf<Subtask?>(null) }
    val datePickerState = rememberDatePickerState(
        initialSelectedDateMillis = uiState.deadlineDate.atStartOfDay(ZoneId.systemDefault())
            .toInstant()
            .toEpochMilli()
    )
    val timePickerState = rememberTimePickerState(
        initialHour = uiState.deadlineTime.hour,
        initialMinute = uiState.deadlineTime.minute
    )

    LaunchedEffect(task.id) {
        viewModel.observeTask(task.id)
    }

    if (deleteSubtaskAlertOpened) {
        AlertDialog(
            containerColor = MaterialTheme.colorScheme.errorContainer,
            iconContentColor = MaterialTheme.colorScheme.onErrorContainer,
            textContentColor = MaterialTheme.colorScheme.onErrorContainer,
            icon = {
                Icon(
                    imageVector = Icons.Outlined.Warning,
                    contentDescription = null
                )
            },
            title = {
                Text(text = stringResource(R.string.confirm_action))
            },
            text = {
                Text(text = stringResource(R.string.task_delete_confirm))
            },
            onDismissRequest = { deleteSubtaskAlertOpened = false },
            confirmButton = {
                TextButton(
                    onClick = {
                        viewModel.removeSubtask(selectedSubtask!!)
                        deleteSubtaskAlertOpened = false
                    }
                ) {
                    Text(
                        text = stringResource(R.string.remove),
                        color = MaterialTheme.colorScheme.error
                    )
                }
            },
            dismissButton = {
                TextButton(
                    onClick = { deleteSubtaskAlertOpened = false }
                ) {
                    Text(
                        text = stringResource(R.string.dismiss),
                        color = MaterialTheme.colorScheme.onErrorContainer
                    )
                }
            }
        )
    }

    if (addSubtaskSheet) {
        AddSubtaskSheet(
            task = task,
            onClose = { addSubtaskSheet = false }
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp, 8.dp, 16.dp, 0.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column(
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = stringResource(R.string.edit_task),
                style = MaterialTheme.typography.displaySmall,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )

            Spacer(modifier = Modifier.height(48.dp))

            TextField(
                value = uiState.title,
                onValueChange = { viewModel.onTitleChange(it) },
                label = { Text(text = stringResource(R.string.task_title)) },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(24.dp))

            ExposedDropdownMenuBox(
                expanded = subjectsDropdownExpanded,
                onExpandedChange = { subjectsDropdownExpanded = !subjectsDropdownExpanded }
            ) {
                TextField(
                    value = uiState.subject?.name ?: "",
                    placeholder = { Text(text = stringResource(R.string.empty_subject)) },
                    onValueChange = { },
                    label = { Text(text = stringResource(R.string.subject)) },
                    trailingIcon = {
                        ExposedDropdownMenuDefaults.TrailingIcon(expanded = subjectsDropdownExpanded)
                    },
                    readOnly = true,
                    singleLine = true,
                    modifier = Modifier
                        .menuAnchor()
                        .fillMaxWidth()
                )

                ExposedDropdownMenu(
                    expanded = subjectsDropdownExpanded,
                    onDismissRequest = { subjectsDropdownExpanded = false }
                ) {
                    uiState.subjects.forEach {
                        DropdownMenuItem(
                            text = { Text(text = it.name) },
                            onClick = {
                                viewModel.onSubjectChange(it)
                                subjectsDropdownExpanded = false
                            }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            WeightDropdownSelector(
                value = uiState.weight,
                expanded = weightDropdownExpanded,
                label = { Text(text = stringResource(R.string.task_weight)) },
                onExpandedChange = { weightDropdownExpanded = !weightDropdownExpanded },
                onDismissRequest = { weightDropdownExpanded = false },
                onWeightChange = { viewModel.onWeightChange(it) },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = stringResource(R.string.deadline),
                style = MaterialTheme.typography.labelMedium,
                modifier = Modifier.padding(0.dp, 0.dp, 0.dp,12.dp)
            )

            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                DateSelector(
                    value = uiState.deadlineDate,
                    datePickerState = datePickerState,
                    onConfirmButtonClick = { viewModel.onDateChange(datePickerState.selectedDateMillis ?: 0)},
                    modifier = Modifier.fillMaxWidth(0.5f)
                )

                Spacer(modifier = Modifier.width(12.dp))

                TimeSelector(
                    value = uiState.deadlineTime,
                    timePickerState = timePickerState,
                    onConfirmButtonClick = { viewModel.onTimeChange(timePickerState.hour, timePickerState.minute) }
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = stringResource(R.string.subtasks),
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )

            Spacer(modifier = Modifier.height(12.dp))

            LazyColumn(
                modifier = Modifier
                    .heightIn(max = 200.dp)
                    .fillMaxWidth()
            ) {
                items(uiState.subtasks) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = it.title,
                            modifier = Modifier.align(Alignment.CenterVertically)
                        )

                        IconButton(
                            onClick = {
                                selectedSubtask = it
                                deleteSubtaskAlertOpened = true
                            }
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Remove,
                                contentDescription = null
                            )
                        }
                    }
                }

                if (uiState.subtasks.count() == 0) {
                    item {
                        Text(
                            text = stringResource(R.string.no_subtasks_placeholder),
                            style = MaterialTheme.typography.labelMedium,
                            textAlign = TextAlign.Center,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedButton(
                onClick = { addSubtaskSheet = true },
                modifier = Modifier.align(Alignment.CenterHorizontally)
            ) {
                Text(text = stringResource(R.string.add))
            }
        }

        TwoButtonsPanel(
            onActionButtonClick = {
                viewModel.edit()
            },
            actionButtonLabel = stringResource(R.string.edit),
            onDismissButtonClick = onClose,
            dismissButtonLabel = stringResource(R.string.close),
            modifier = Modifier.fillMaxWidth()
        )
    }
}