package com.xueaaaa.tasksvc.domain.usecase.task

import com.xueaaaa.tasksvc.domain.model.task.Task
import com.xueaaaa.tasksvc.domain.repository.task.TaskRepository
import javax.inject.Inject

class EditTaskUseCase @Inject constructor(
    private val repo: TaskRepository
) {
    suspend fun edit(task: Task) {
        repo.update(task)
    }
}