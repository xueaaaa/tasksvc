package com.xueaaaa.tasksvc.ui.screens.overview

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.xueaaaa.tasksvc.domain.model.subtask.Subtask
import com.xueaaaa.tasksvc.domain.model.task.Task
import com.xueaaaa.tasksvc.domain.usecase.subtask.EditSubtaskUseCase
import com.xueaaaa.tasksvc.domain.usecase.subtask.RemoveSubtaskUseCase
import com.xueaaaa.tasksvc.domain.usecase.task.EditTaskUseCase
import com.xueaaaa.tasksvc.domain.usecase.task.GetTasksUseCase
import com.xueaaaa.tasksvc.domain.usecase.task.RemoveTaskUseCase
import com.xueaaaa.tasksvc.domain.usecase.task.SearchTasksUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.LocalDate
import javax.inject.Inject

@HiltViewModel
class OverviewViewModel @Inject constructor(
    private val getTasksUseCase: GetTasksUseCase,
    private val searchTasksUseCase: SearchTasksUseCase,
    private val editTaskUseCase: EditTaskUseCase,
    private val editSubtaskUseCase: EditSubtaskUseCase,
    private val removeTaskUseCase: RemoveTaskUseCase,
    private val removeSubtaskUseCase: RemoveSubtaskUseCase
) : ViewModel() {
    private val _uiState = MutableStateFlow(OverviewUiState())
    val uiState = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            getTasksUseCase.invoke().collect { new ->
                _uiState.update {
                    it.copy(
                        tasks = new,
                        todayTasks = new.filter { task -> task.deadlineDate.toLocalDate() == LocalDate.now() },
                        todaySubtasks = new.flatMap { task -> task.subtasks.filter { subtask -> subtask.deadlineDate.toLocalDate() == LocalDate.now() } }
                    )
                }
            }
        }
    }

    fun onSearchInputChange(value: String) {
        _uiState.update {
            it.copy(
                searchInput = value
            )
        }
    }

    fun search() {
        viewModelScope.launch {
            searchTasksUseCase.invoke(uiState.value.searchInput).collect { searched ->
                _uiState.update {
                    it.copy(
                        tasks = searched
                    )
                }
            }
        }
    }

    fun changeTaskCompletedStatus(task: Task) {
        viewModelScope.launch {
            editTaskUseCase.edit(
                task.copy(
                    completed = !task.completed
                )
            )
        }
    }

    fun changeSubtaskCompletedStatus(subtask: Subtask) {
        viewModelScope.launch(Dispatchers.IO) {
            editSubtaskUseCase.edit(
                subtask.copy(
                    completed = !subtask.completed
                )
            )
        }
    }

    fun removeTask(task: Task) {
        viewModelScope.launch {
            removeTaskUseCase.invoke(task)
        }
    }

    fun removeSubtask(subtask: Subtask) {
        viewModelScope.launch(Dispatchers.IO) {
            removeSubtaskUseCase.invoke(subtask)
        }
    }
}

data class OverviewUiState(
    val searchInput: String = "",
    val tasks: List<Task> = listOf(),
    val todayTasks: List<Task> = listOf(),
    val todaySubtasks: List<Subtask> = listOf()
)