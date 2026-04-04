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
import com.xueaaaa.tasksvc.ui.components.DateSelector
import com.xueaaaa.tasksvc.ui.components.TimeSelector
import com.xueaaaa.tasksvc.ui.components.TwoButtonsPanel
import com.xueaaaa.tasksvc.ui.components.WeightDropdownSelector
import java.time.LocalTime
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
    val datePickerState = rememberDatePickerState()
    val timePickerState = rememberTimePickerState(
        initialHour = LocalTime.now().hour,
        initialMinute = LocalTime.now().minute
    )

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
        }

        TwoButtonsPanel(
            onActionButtonClick = {
                viewModel.add()
                if (uiState.state is UiState.Success) onClose()
            },
            actionButtonLabel = stringResource(R.string.add),
            onDismissButtonClick = onClose,
            dismissButtonLabel = stringResource(R.string.close),
            modifier = Modifier.fillMaxWidth()
        )
    }
}