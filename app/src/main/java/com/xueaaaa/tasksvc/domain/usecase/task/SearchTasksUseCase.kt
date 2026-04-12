package com.xueaaaa.tasksvc.domain.usecase.task

import com.xueaaaa.tasksvc.domain.model.task.Task
import com.xueaaaa.tasksvc.domain.repository.task.TaskRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class SearchTasksUseCase @Inject constructor(
    private val repo: TaskRepository
) {
    fun invoke(title: String): Flow<List<Task>> {
        return repo.getByTitlePart(title)
    }
}