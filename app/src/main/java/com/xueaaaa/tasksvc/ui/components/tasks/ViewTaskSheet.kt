package com.xueaaaa.tasksvc.ui.components.tasks

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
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
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.xueaaaa.tasksvc.R
import com.xueaaaa.tasksvc.domain.model.subject.Subject
import com.xueaaaa.tasksvc.domain.model.subtask.Subtask
import com.xueaaaa.tasksvc.domain.model.task.Task
import com.xueaaaa.tasksvc.domain.model.task.calculateDeadlineScale
import com.xueaaaa.tasksvc.domain.model.task.remainingEpochSeconds
import com.xueaaaa.tasksvc.domain.model.weight.Weight
import com.xueaaaa.tasksvc.domain.util.formattedDate
import com.xueaaaa.tasksvc.domain.util.formattedTime
import com.xueaaaa.tasksvc.ui.components.WeightChip
import com.xueaaaa.tasksvc.ui.components.subjects.ViewSubjectSheet
import com.xueaaaa.tasksvc.ui.components.subtasks.AddSubtaskSheet
import com.xueaaaa.tasksvc.ui.theme.TasksvcTheme
import java.time.LocalDateTime

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ViewTaskSheet(
    task: Task,
    onClose: () -> Unit
) {
    var addSubtaskSheet by remember { mutableStateOf(false) }
    var viewSubjectSheet by remember { mutableStateOf(false) }
    var subtasks by remember { mutableStateOf(task.subtasks) }

    if (addSubtaskSheet) {
        ModalBottomSheet(
            onDismissRequest = { addSubtaskSheet = false },
            sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
        ) {
            AddSubtaskSheet(
                task = task,
                onSubtaskAdded = { subtasks = subtasks + it },
                onClose = { addSubtaskSheet = false }
            )
        }
    }

    if (viewSubjectSheet) {
        ModalBottomSheet(
            onDismissRequest = { viewSubjectSheet = false },
            sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
        ) {
            ViewSubjectSheet(
                subject = task.subject,
                onClose = { viewSubjectSheet = false }
            )
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp, 8.dp, 16.dp, 0.dp),
        verticalArrangement = Arrangement.SpaceBetween,
    ) {
        Column(
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = task.title,
                style = MaterialTheme.typography.displaySmall,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )

            Spacer(modifier = Modifier.height(24.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = stringResource(R.string.deadline) + ":",
                )

                Spacer(modifier = Modifier.width(8.dp))

                Column(modifier = Modifier.fillMaxWidth(0.75f)) {
                    if (task.remainingEpochSeconds() > 0) {
                        LinearProgressIndicator(
                            progress = { task.calculateDeadlineScale() },
                            strokeCap = StrokeCap.Butt,
                            modifier = Modifier.fillMaxWidth()
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = task.creationDate.formattedDate() + '\n' + task.creationDate.formattedTime(),
                                style = MaterialTheme.typography.labelSmall,
                            )

                            Spacer(modifier = Modifier.width(4.dp))

                            Text(
                                text = stringResource(R.string.days_left).replace(
                                    "%s",
                                    (task.remainingEpochSeconds() / 60f / 60f / 24f).toInt()
                                        .toString()
                                ),
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.secondary
                            )

                            Spacer(modifier = Modifier.width(4.dp))

                            Text(
                                text = task.deadlineDate.formattedDate() + '\n' + task.deadlineDate.formattedTime(),
                                style = MaterialTheme.typography.labelSmall,
                                textAlign = TextAlign.End
                            )
                        }
                    }
                    else Text(
                        text = task.deadlineDate.formattedDate() + " " + task.deadlineDate.formattedTime(),
                        color = MaterialTheme.colorScheme.error,
                        modifier = Modifier.align(Alignment.End)
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = stringResource(R.string.subject) + ":",
                    modifier = Modifier.align(Alignment.CenterVertically)
                )

                Spacer(modifier = Modifier.width(8.dp))

                FilledTonalButton(
                    onClick = { viewSubjectSheet = true }
                ) {
                    Text(text = task.subject.name)
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = stringResource(R.string.weight) + ":",
                    modifier = Modifier.align(Alignment.CenterVertically)
                )

                Spacer(modifier = Modifier.width(8.dp))

                WeightChip(weight = task.weight)
            }

            Spacer(modifier = Modifier.height(48.dp))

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
                items(subtasks) {
                    Text(text = it.title)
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

        Button(
            onClick = onClose,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        ) {
            Text(text = stringResource(R.string.close))
        }
    }
}

@Composable
@Preview
fun ViewTaskSheetPreview() {
    TasksvcTheme() {
        Surface() {
            ViewTaskSheet(
                task = Task(
                    id = 1,
                    title = "Test task",
                    subject = Subject(
                        name = "Test subject",
                        weight = Weight.MEDIUM,
                        teachers = listOf()
                    ),
                    creationDate = LocalDateTime.of(2025, 1, 1, 12, 0),
                    deadlineDate = LocalDateTime.of(2027, 1, 1, 12, 0),
                    weight = Weight.CRITICAL,
                    subtasks = listOf(
                        Subtask(
                            taskId = 1,
                            title = "Test subtask",
                            creationDate = LocalDateTime.now(),
                            deadlineDate = LocalDateTime.now().plusDays(10),
                            completed = false,
                            comments = listOf()
                        )
                    ),
                    completed = false,
                    comments = listOf()
                ),
            ) { }
        }
    }
}