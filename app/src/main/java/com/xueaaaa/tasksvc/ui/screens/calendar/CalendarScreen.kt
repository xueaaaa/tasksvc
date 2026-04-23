package com.xueaaaa.tasksvc.ui.screens.calendar

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.capitalize
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.xueaaaa.tasksvc.R
import com.xueaaaa.tasksvc.ui.components.subtasks.SubtaskCard
import com.xueaaaa.tasksvc.ui.components.subtasks.ViewSubtaskSheet
import com.xueaaaa.tasksvc.ui.components.tasks.TaskCard
import com.xueaaaa.tasksvc.ui.components.tasks.ViewTaskSheet
import io.github.boguszpawlowski.composecalendar.SelectableCalendar
import io.github.boguszpawlowski.composecalendar.header.DefaultMonthHeader
import io.github.boguszpawlowski.composecalendar.kotlinxDateTime.now
import io.github.boguszpawlowski.composecalendar.rememberSelectableCalendarState
import kotlinx.datetime.DayOfWeek
import kotlinx.datetime.LocalDate
import kotlinx.datetime.toJavaLocalDate
import java.time.format.DateTimeFormatter
import java.time.format.TextStyle
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CalendarScreen(
    viewModel: CalendarViewModel = hiltViewModel()
) {
    val uiState = viewModel.uiState.collectAsStateWithLifecycle()
    val calendarState = rememberSelectableCalendarState()
    var viewTaskSheet by remember { mutableStateOf(false) }
    var viewSubtaskSheet by remember { mutableStateOf(false) }
    var selectedTaskId by remember { mutableStateOf(0) }
    var selectedSubtaskId by remember { mutableStateOf(0) }
    val selectedTask = uiState.value.selectedDateTasks.find { it.id == selectedTaskId }
    val selectedSubtask = uiState.value.selectedDateSubtasks.find { it.id == selectedSubtaskId }

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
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

            if (viewSubtaskSheet) {
                ModalBottomSheet(
                    onDismissRequest = { viewSubtaskSheet = false },
                    sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
                ) {
                    ViewSubtaskSheet(
                        subtask = selectedSubtask!!,
                        onClose = { viewSubtaskSheet = false }
                    )
                }
            }

            val locale = Locale.getDefault()
            val formatter = DateTimeFormatter.ofPattern("LLLL yyyy", locale)
            SelectableCalendar(
                calendarState = calendarState,
                monthHeader = { monthState ->
                    Text(
                        text = monthState.currentMonth.atDay(1).format(formatter).capitalize(locale),
                        style = MaterialTheme.typography.headlineMedium,
                        textAlign = TextAlign.Center,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.fillMaxWidth()
                    )
                },
                daysOfWeekHeader = {
                    Row {
                        it.forEach { day ->
                            Text(
                                text = day.getDisplayName(TextStyle.SHORT, locale),
                                style = MaterialTheme.typography.bodySmall,
                                textAlign = TextAlign.Center,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                },
                dayContent = { day ->
                    val tasks = uiState.value.tasks.filter {
                        it.deadlineDate.toLocalDate() == day.date && !it.completed
                    }
                    val subtasks = uiState.value.subtasks.filter {
                        it.deadlineDate.toLocalDate() == day.date && !it.completed
                    }

                    Column(
                        modifier = Modifier
                            .padding(4.dp)
                            .fillMaxWidth()
                            .clickable { viewModel.onSelectedDateChange(day.date) },
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = day.date.dayOfMonth.toString(),
                            textAlign = TextAlign.Center,
                            color = if (day.date == uiState.value.selectedDate) MaterialTheme.colorScheme.primary
                                    else if (day.date.dayOfWeek == DayOfWeek.SUNDAY) MaterialTheme.colorScheme.error
                                    else if (day.date.isBefore(LocalDate.now().toJavaLocalDate())) MaterialTheme.colorScheme.onSurfaceVariant
                                    else Color.Unspecified
                        )

                        if ((!tasks.isEmpty() || !subtasks.isEmpty()) && !day.date.isBefore(LocalDate.now().toJavaLocalDate()))
                            Box(
                                modifier = Modifier
                                    .size(4.dp)
                                    .background(MaterialTheme.colorScheme.secondary, CircleShape)
                            )
                    }
                }
            )

            Spacer(modifier = Modifier.height(12.dp))

            LazyColumn(modifier = Modifier.fillMaxSize()) {
                if (uiState.value.selectedDateTasks.count() + uiState.value.selectedDateSubtasks.count() > 0) {
                    items(uiState.value.selectedDateTasks) {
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

                    items(uiState.value.selectedDateSubtasks) {
                        SubtaskCard(
                            subtask = it,
                            onViewSubtask = { },
                            onCheckedChange = { viewModel.changeSubtaskCompletedStatus(it) },
                            onRemoveButtonClick = { viewModel.removeSubtask(it) },
                        )
                    }
                }
                else {
                    item {
                        Text(
                            text = stringResource(R.string.no_date_tasks_placeholder),
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.fillMaxSize()
                        )
                    }
                }
            }
        }
    }
}