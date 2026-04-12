package com.xueaaaa.tasksvc.ui.components.tasks

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.outlined.Warning
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.xueaaaa.tasksvc.R
import com.xueaaaa.tasksvc.domain.model.task.Task
import com.xueaaaa.tasksvc.domain.model.task.calculateDeadlineScale
import com.xueaaaa.tasksvc.ui.components.DropdownButton

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TaskCard(
    task: Task,
    onViewTask: () -> Unit,
    onCheckedChange: (Boolean) -> Unit,
    onRemoveButtonClick: () -> Unit
) {
    var actionsExpanded by remember { mutableStateOf(false) }
    var editTaskSheetOpened by remember { mutableStateOf(false) }
    var deleteTaskAlertOpened by remember { mutableStateOf(false) }

    if (deleteTaskAlertOpened) {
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
            onDismissRequest = { deleteTaskAlertOpened = false },
            confirmButton = {
                TextButton(
                    onClick = {
                        onRemoveButtonClick()
                        deleteTaskAlertOpened = false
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
                    onClick = { deleteTaskAlertOpened = false }
                ) {
                    Text(
                        text = stringResource(R.string.dismiss),
                        color = MaterialTheme.colorScheme.onErrorContainer
                    )
                }
            }
        )
    }

    if (editTaskSheetOpened) {
        ModalBottomSheet(
            onDismissRequest = { editTaskSheetOpened = false },
            sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
        ) {
            EditTaskSheet(
                task = task,
                onClose = { editTaskSheetOpened = false }
            )
        }
    }

    Card(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxWidth()
            .clickable(
                onClick = onViewTask
            )
    ) {
        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            Row() {
                Checkbox(
                    checked = task.completed,
                    onCheckedChange = onCheckedChange,
                    modifier = Modifier.align(Alignment.CenterVertically)
                )

                Text(
                    text = task.title,
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.padding(8.dp)
                )
            }


            Row(horizontalArrangement = Arrangement.End) {
                Box(
                    modifier = Modifier
                        .height(4.dp)
                        .width(20.dp)
                        .align(Alignment.CenterVertically),
                    contentAlignment = Alignment.Center,
                ) {
                    LinearProgressIndicator(
                        progress = { task.calculateDeadlineScale() },
                        strokeCap = StrokeCap.Round,
                        modifier = Modifier.rotate(-90f)
                    )
                }

                DropdownButton(
                    expanded = actionsExpanded,
                    onExpand = { actionsExpanded = true },
                    onDismissRequest = { actionsExpanded = false }
                ) {
                    DropdownMenuItem(
                        text = { Text(text = stringResource(R.string.edit)) },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Filled.Edit,
                                contentDescription = null
                            )
                        },
                        onClick = {
                            editTaskSheetOpened = true
                            actionsExpanded = false
                        }
                    )

                    HorizontalDivider(
                        modifier = Modifier.padding(4.dp)
                    )

                    DropdownMenuItem(
                        text = {
                            Text(
                                text = stringResource(R.string.remove),
                                color = MaterialTheme.colorScheme.error
                            )
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Filled.Remove,
                                tint = MaterialTheme.colorScheme.error,
                                contentDescription = null
                            )
                        },
                        onClick = {
                            deleteTaskAlertOpened = true
                            actionsExpanded = false
                        }
                    )
                }
            }
        }
    }
}