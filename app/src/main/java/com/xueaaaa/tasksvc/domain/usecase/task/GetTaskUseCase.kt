package com.xueaaaa.tasksvc.domain.usecase.task

import com.xueaaaa.tasksvc.domain.model.task.Task
import com.xueaaaa.tasksvc.domain.repository.task.TaskRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetTaskUseCase @Inject constructor(
    private val repo: TaskRepository
) {
    suspend fun byId(id: Int): Flow<Task> {
        return repo.getById(id)
    }
}