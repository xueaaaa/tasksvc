package com.xueaaaa.tasksvc.ui.components.subtasks

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.xueaaaa.tasksvc.domain.model.subtask.Subtask
import com.xueaaaa.tasksvc.domain.usecase.subtask.EditSubtaskUseCase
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
class EditSubtaskSheetViewModel @Inject constructor(
    private val editSubtaskUseCase: EditSubtaskUseCase,
): ViewModel() {
    private val _uiState = MutableStateFlow(EditSubtaskUiState())
    val uiState = _uiState.asStateFlow()

    fun loadSubtask(subtask: Subtask) {
        _uiState.update {
            it.copy(
                subtask = subtask,
                id = subtask.id,
                title = subtask.title,
                deadlineDate = subtask.deadlineDate.toLocalDate(),
                deadlineTime = subtask.deadlineDate.toLocalTime(),
            )
        }
    }

    fun onTitleChange(value: String) {
        _uiState.update {
            it.copy(
                title = value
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

    fun edit() {
        val state = uiState.value

        viewModelScope.launch(Dispatchers.IO) {
            editSubtaskUseCase.edit(
                state.subtask!!.copy(
                    title = state.title,
                    deadlineDate = LocalDateTime.of(state.deadlineDate, state.deadlineTime),
                )
            )
        }
    }
}

data class EditSubtaskUiState(
    val id: Int = 0,
    val subtask: Subtask? = null,

    val title: String = "",
    val deadlineDate: LocalDate = LocalDate.now(),
    val deadlineTime: LocalTime = LocalTime.now()
)