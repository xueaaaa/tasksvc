package com.xueaaaa.tasksvc.ui.components.tasks

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.xueaaaa.tasksvc.domain.model.subject.Subject
import com.xueaaaa.tasksvc.domain.model.subtask.Subtask
import com.xueaaaa.tasksvc.domain.model.task.Task
import com.xueaaaa.tasksvc.domain.model.weight.Weight
import com.xueaaaa.tasksvc.domain.usecase.subject.GetSubjectsUseCase
import com.xueaaaa.tasksvc.domain.usecase.subtask.RemoveSubtaskUseCase
import com.xueaaaa.tasksvc.domain.usecase.task.EditTaskUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.Instant
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime
import java.time.ZoneOffset
import javax.inject.Inject

@HiltViewModel
class EditTaskSheetViewModel @Inject constructor(
    private val editTaskUseCase: EditTaskUseCase,
    private val getSubjectsUseCase: GetSubjectsUseCase,
    private val removeSubtaskUseCase: RemoveSubtaskUseCase
): ViewModel() {
    private val _uiState = MutableStateFlow(EditTaskUiState())
    val uiState = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            getSubjectsUseCase.invoke().collect { new ->
                _uiState.update {
                    it.copy(
                        subjects = new
                    )
                }
            }
        }
    }

    fun loadTask(task: Task) {
        if (uiState.value.id != 0) return;

        _uiState.update {
            it.copy(
                id = task.id,
                task = task,
                title = task.title,
                subject = task.subject,
                subtasks = task.subtasks,
                deadlineDate = task.deadlineDate.toLocalDate(),
                deadlineTime = task.deadlineDate.toLocalTime(),
                weight = task.weight
            )
        }
    }

    fun onSubtaskAdded(value: Subtask) {
        _uiState.update {
            it.copy(
                subtasks = uiState.value.subtasks + value
            )
        }
    }

    fun removeSubtask(value: Subtask) {
        viewModelScope.launch(Dispatchers.IO) {
            removeSubtaskUseCase.invoke(value)

            _uiState.update {
                it.copy(
                    subtasks = uiState.value.subtasks - value
                )
            }
        }
    }

    fun onTitleChange(value: String) {
        _uiState.update {
            it.copy(
                title = value
            )
        }
    }

    fun onSubjectChange(value: Subject) {
        _uiState.update {
            it.copy(
                subject = value
            )
        }
    }

    fun onDateChange(value: Long) {
        _uiState.update {
            it.copy(
                deadlineDate = Instant
                    .ofEpochMilli(value)
                    .atZone(ZoneOffset.systemDefault())
                    .toLocalDate()
            )
        }
    }

    fun onTimeChange(hour: Int, minute: Int) {
        _uiState.update {
            it.copy(
                deadlineTime = LocalTime.of(hour, minute)
            )
        }
    }

    fun onWeightChange(value: Weight) {
        _uiState.update {
            it.copy(
                weight = value
            )
        }
    }

    fun edit() {
        val state = uiState.value

        viewModelScope.launch {
            editTaskUseCase.edit(
                state.task!!.copy(
                    title = state.title,
                    subject = state.subject!!,
                    deadlineDate = LocalDateTime.of(state.deadlineDate, state.deadlineTime),
                    weight = state.weight
                )
            )
        }
    }
}

data class EditTaskUiState(
    val id: Int = 0,
    val task: Task? = null,
    val subjects: List<Subject> = listOf(),

    val title: String = "",
    val subject: Subject? = null,
    val subtasks: List<Subtask> = listOf(),
    val deadlineDate: LocalDate = LocalDate.now(),
    val deadlineTime: LocalTime = LocalTime.now(),
    val weight: Weight = Weight.LOW
)