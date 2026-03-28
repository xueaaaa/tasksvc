package com.xueaaaa.tasksvc.ui.components.tasks

import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.gestures.waitForUpOrCancellation
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.DateRange
import androidx.compose.material.icons.outlined.Timer
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TimeInput
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.material3.rememberTimePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.PointerEventPass
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.xueaaaa.tasksvc.R
import com.xueaaaa.tasksvc.domain.model.ui.UiState
import com.xueaaaa.tasksvc.domain.model.weight.Weight
import java.time.format.DateTimeFormatter
import java.time.format.FormatStyle
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddTaskSheet(
    onClose: () -> Unit,
    viewModel: AddTaskSheetViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    var subjectsDropdownExpanded by remember { mutableStateOf(false) }
    var weightDropdownExpanded by remember { mutableStateOf(false) }
    var showDateModal by remember { mutableStateOf(false) }
    var showTimeModal by remember { mutableStateOf(false) }
    val datePickerState = rememberDatePickerState()
    val timePickerState = rememberTimePickerState()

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
                text = stringResource(R.string.add_task),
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

            ExposedDropdownMenuBox(
                expanded = weightDropdownExpanded,
                onExpandedChange = { weightDropdownExpanded = !weightDropdownExpanded }
            ) {
                TextField(
                    value = when (uiState.weight) {
                        Weight.LOW -> stringResource(R.string.low)
                        Weight.MEDIUM -> stringResource(R.string.medium)
                        Weight.HIGH -> stringResource(R.string.high)
                        Weight.CRITICAL -> stringResource(R.string.critical)
                    },
                    onValueChange = {},
                    label = { Text(text = stringResource(R.string.subject_weight)) },
                    trailingIcon = {
                        ExposedDropdownMenuDefaults.TrailingIcon(expanded = weightDropdownExpanded)
                    },
                    readOnly = true,
                    singleLine = true,
                    modifier = Modifier
                        .menuAnchor()
                        .fillMaxWidth()
                )

                ExposedDropdownMenu(
                    expanded = weightDropdownExpanded,
                    onDismissRequest = { weightDropdownExpanded = false }
                ) {
                    Weight.entries.forEach {
                        DropdownMenuItem(
                            text = {
                                Text(
                                    text = when (it) {
                                        Weight.LOW -> stringResource(R.string.low)
                                        Weight.MEDIUM -> stringResource(R.string.medium)
                                        Weight.HIGH -> stringResource(R.string.high)
                                        Weight.CRITICAL -> stringResource(R.string.critical)
                                    }
                                )
                            },
                            onClick = {
                                viewModel.onWeightChange(it)
                                weightDropdownExpanded = false
                            }
                        )
                    }
                }
            }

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
                TextField(
                    value = uiState.deadlineDate.format(
                        DateTimeFormatter
                            .ofLocalizedDate(FormatStyle.MEDIUM)
                            .withLocale(Locale.getDefault())
                    ),
                    label = { Text(text = stringResource(R.string.date)) },
                    trailingIcon = {
                        Icon(
                            imageVector = Icons.Outlined.DateRange,
                            contentDescription = stringResource(R.string.date)
                        )
                    },
                    onValueChange = { },
                    readOnly = true,
                    singleLine = true,
                    modifier = Modifier
                        .fillMaxWidth(0.5f)
                        .pointerInput(uiState.deadlineDate) {
                            awaitEachGesture {
                                awaitFirstDown(pass = PointerEventPass.Initial)
                                val upEvent = waitForUpOrCancellation(pass = PointerEventPass.Initial)
                                if (upEvent != null) showDateModal = true
                            }
                        }
                )

                if (showDateModal) {
                    DatePickerDialog(
                        onDismissRequest = { showDateModal = false },
                        confirmButton = {
                            TextButton(
                                onClick = {
                                    viewModel.onDateChange(datePickerState.selectedDateMillis ?: 0)
                                    showDateModal = false
                                }
                            ) {
                                Text(text = stringResource(R.string.ok))
                            }
                        },
                        dismissButton = {
                            TextButton(
                                onClick = { showDateModal = false }
                            ) {
                                Text(text = stringResource(R.string.dismiss))
                            }
                        }
                    ) {
                        DatePicker(state = datePickerState)
                    }
                }

                Spacer(modifier = Modifier.width(12.dp))

                TextField(
                    value = uiState.deadlineTime.format(
                        DateTimeFormatter
                            .ofLocalizedTime(FormatStyle.SHORT)
                            .withLocale(Locale.getDefault())
                    ),
                    onValueChange = {},
                    label = { Text(text = stringResource(R.string.time)) },
                    trailingIcon = {
                        Icon(
                            imageVector = Icons.Outlined.Timer,
                            contentDescription = stringResource(R.string.time)
                        )
                    },
                    singleLine = true,
                    readOnly = true,
                    modifier = Modifier
                        .pointerInput(uiState.deadlineTime) {
                            awaitEachGesture {
                                awaitFirstDown(pass = PointerEventPass.Initial)
                                val upEvent =
                                    waitForUpOrCancellation(pass = PointerEventPass.Initial)
                                if (upEvent != null) showTimeModal = true
                            }
                        }
                )

                if (showTimeModal) {
                    AlertDialog(
                        onDismissRequest = { showTimeModal = false },
                        confirmButton = {
                            TextButton(
                                onClick = {
                                    viewModel.onTimeChange(timePickerState.hour, timePickerState.minute)
                                    showTimeModal = false
                                }
                            ) {
                                Text(text = stringResource(R.string.ok))
                            }
                        },
                        dismissButton = {
                            TextButton(
                                onClick = { showTimeModal = false }
                            ) {
                                Text(text = stringResource(R.string.dismiss))
                            }
                        },
                        text = {
                            TimeInput(state = timePickerState)
                        }
                    )
                }
            }
        }

        Row(
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier.fillMaxWidth()
        ) {
            Button(
                onClick = {
                    viewModel.add()
                    if (uiState.state is UiState.Success) onClose()
                },
                modifier = Modifier.padding(0.dp, 0.dp, 12.dp, 0.dp)
            ) {
                Text(text = stringResource(R.string.add))
            }

            OutlinedButton(onClick = onClose) {
                Text(text = stringResource(R.string.close))
            }
        }
    }
}