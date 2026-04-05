package com.xueaaaa.tasksvc.ui.components.subtasks

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.xueaaaa.tasksvc.R
import com.xueaaaa.tasksvc.domain.model.subtask.Subtask
import com.xueaaaa.tasksvc.domain.model.task.Task
import com.xueaaaa.tasksvc.domain.model.ui.UiState
import com.xueaaaa.tasksvc.domain.usecase.subtask.AddSubtaskUseCase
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
class AddSubtaskSheetViewModel @Inject constructor(
    val addSubtaskUseCase: AddSubtaskUseCase
): ViewModel() {
    private val _uiState = MutableStateFlow(AddSubtaskUiState())
    val uiState = _uiState.asStateFlow()

    fun setMainTask(task: Task) {
        _uiState.update {
            it.copy(
                mainTask = task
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

    fun add(onSubtaskAdded: (Subtask) -> Unit) {
        viewModelScope.launch(Dispatchers.IO) {
            val state = uiState.value

            val result = addSubtaskUseCase.invoke(
                task = state.mainTask,
                title = state.title,
                deadlineDate = LocalDateTime.of(state.deadlineDate, state.deadlineTime)
            )

            if (result.isSuccess) {
                _uiState.update {
                    updateUiState(UiState.Success(Unit))
                    it.copy(
                        title = "",
                        deadlineDate = LocalDate.now(),
                        deadlineTime = LocalTime.now(),
                    )
                }
                onSubtaskAdded(result.getOrNull()!!)
            } else updateUiState(
                UiState.Error(
                    result.exceptionOrNull()!!.message?.toInt()
                        ?: R.string.unknown_error
                )
            )
        }
    }

    fun updateUiState(state: UiState<Unit>) {
        _uiState.update {
            it.copy(
                state = state
            )
        }
    }
}

data class AddSubtaskUiState(
    val state: UiState<Unit> = UiState.Idle,

    val mainTask: Task? = null,
    val title: String = "",
    val deadlineDate: LocalDate = LocalDate.now(),
    val deadlineTime: LocalTime = LocalTime.now()
)