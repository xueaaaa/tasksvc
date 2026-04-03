package com.xueaaaa.tasksvc.domain.usecase.task

import com.xueaaaa.tasksvc.domain.model.task.Task
import com.xueaaaa.tasksvc.domain.repository.task.TaskRepository
import javax.inject.Inject

class RemoveTaskUseCase @Inject constructor(
    private val repo: TaskRepository
) {
    suspend fun invoke(task: Task) {
        repo.delete(task)
    }
}