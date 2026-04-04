package com.xueaaaa.tasksvc.ui.screens.overview

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.xueaaaa.tasksvc.domain.model.task.Task
import com.xueaaaa.tasksvc.domain.usecase.task.EditTaskUseCase
import com.xueaaaa.tasksvc.domain.usecase.task.GetTasksUseCase
import com.xueaaaa.tasksvc.domain.usecase.task.RemoveTaskUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class OverviewViewModel @Inject constructor(
    private val getTasksUseCase: GetTasksUseCase,
    private val editTaskUseCase: EditTaskUseCase,
    private val removeTaskUseCase: RemoveTaskUseCase
) : ViewModel() {
    private val _uiState = MutableStateFlow(OverviewUiState())
    val uiState = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            getTasksUseCase.invoke().collect { new ->
                _uiState.update {
                    it.copy(
                        tasks = new
                    )
                }
            }
        }
    }

    fun changeCompletedStatus(task: Task) {
        viewModelScope.launch {
            editTaskUseCase.edit(
                task.copy(
                    completed = !task.completed
                )
            )
        }
    }

    fun remove(task: Task) {
        viewModelScope.launch {
            removeTaskUseCase.invoke(task)
        }
    }
}

data class OverviewUiState(
    val tasks: List<Task> = listOf()
)