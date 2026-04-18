package com.xueaaaa.tasksvc.domain.usecase.task

import com.xueaaaa.tasksvc.domain.model.task.Task
import com.xueaaaa.tasksvc.domain.model.task.calculateDeadlineScale
import com.xueaaaa.tasksvc.domain.repository.task.TaskRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class GetTasksUseCase @Inject constructor(
    private val repo: TaskRepository
) {
    fun invoke(): Flow<List<Task>> {
        return repo.getAll()
            .map { list ->
                list.sortedWith(
                    compareBy<Task> { it.completed }
                        .thenByDescending{ it.calculateDeadlineScale() }
                        .thenBy { it.title }
                )
            }
    }
}