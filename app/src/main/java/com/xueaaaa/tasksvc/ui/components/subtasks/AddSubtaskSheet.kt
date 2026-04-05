package com.xueaaaa.tasksvc.ui.components.subtasks

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.material3.rememberTimePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.xueaaaa.tasksvc.R
import com.xueaaaa.tasksvc.domain.model.subtask.Subtask
import com.xueaaaa.tasksvc.domain.model.task.Task
import com.xueaaaa.tasksvc.ui.components.DateSelector
import com.xueaaaa.tasksvc.ui.components.TimeSelector
import com.xueaaaa.tasksvc.ui.components.TwoButtonsPanel
import java.time.LocalTime

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddSubtaskSheet(
    task: Task,
    onSubtaskAdded: (Subtask) -> Unit,
    onClose: () -> Unit,
    viewModel: AddSubtaskSheetViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val datePickerState = rememberDatePickerState()
    val timePickerState = rememberTimePickerState(
        initialHour = LocalTime.now().hour,
        initialMinute = LocalTime.now().minute
    )

    viewModel.setMainTask(task)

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
                text = stringResource(R.string.add_subtask),
                style = MaterialTheme.typography.displaySmall,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )

            Spacer(modifier = Modifier.height(48.dp))

            TextField(
                value = uiState.mainTask?.title ?: "",
                onValueChange = {},
                label = { Text(text = stringResource(R.string.main_task)) },
                enabled = false,
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(24.dp))

            TextField(
                value = uiState.title,
                onValueChange = { viewModel.onTitleChange(it) },
                label = { Text(text = stringResource(R.string.subtask_title)) },
                singleLine = true,
                maxLines = 1,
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
                viewModel.add(onSubtaskAdded)
                onClose()
            },
            actionButtonLabel = stringResource(R.string.add),
            onDismissButtonClick = onClose,
            dismissButtonLabel = stringResource(R.string.close),
            modifier = Modifier.fillMaxWidth()
        )
    }
}