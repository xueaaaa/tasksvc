package com.xueaaaa.tasksvc.ui.components.tasks

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.xueaaaa.tasksvc.R
import com.xueaaaa.tasksvc.domain.model.task.Task
import com.xueaaaa.tasksvc.ui.components.WeightChip
import java.time.LocalDateTime
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.time.format.FormatStyle
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ViewTaskSheet(
    task: Task,
    onViewSubject: () -> Unit,
    onClose: () -> Unit
) {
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
                    modifier = Modifier.align(Alignment.CenterVertically)
                )

                Spacer(modifier = Modifier.width(8.dp))

                val now = LocalDateTime.now().atZone(ZoneId.systemDefault()).toEpochSecond()
                val ddDate = task.deadlineDate.atZone(ZoneId.systemDefault()).toEpochSecond()
                val createdAt = task.creationDate.atZone(ZoneId.systemDefault()).toEpochSecond()
                val remain = ddDate - now

                Column(modifier = Modifier.fillMaxWidth(0.75f)) {
                    LinearProgressIndicator(
                        progress = {(1 - (remain / (ddDate - createdAt).toFloat())).coerceIn(0f, 1f) },
                        strokeCap = StrokeCap.Butt,
                        modifier = Modifier.fillMaxWidth()
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = task.creationDate.format(
                                DateTimeFormatter
                                    .ofLocalizedDate(FormatStyle.MEDIUM)
                                    .withLocale(Locale.getDefault())
                            ) + '\n' + task.creationDate.format(DateTimeFormatter
                                .ofLocalizedTime(FormatStyle.SHORT)
                                .withLocale(Locale.getDefault())),
                            style = MaterialTheme.typography.labelSmall,
                        )

                        Text(
                            text = stringResource(R.string.days_left).replace(
                                "%s",
                                (remain / 60f / 60f / 24f).toInt().toString()
                            ),
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.secondary
                        )
                        Text(
                            text = task.deadlineDate.format(
                                DateTimeFormatter
                                    .ofLocalizedDate(FormatStyle.MEDIUM)
                                    .withLocale(Locale.getDefault())
                            ) + '\n' + task.deadlineDate.format(DateTimeFormatter
                                .ofLocalizedTime(FormatStyle.SHORT)
                                .withLocale(Locale.getDefault())),
                            style = MaterialTheme.typography.labelSmall,
                            textAlign = TextAlign.End
                        )
                    }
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
                    onClick = onViewSubject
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
                    text = stringResource(R.string.weight) + ":"
                )

                Spacer(modifier = Modifier.width(8.dp))

                WeightChip(weight = task.weight)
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