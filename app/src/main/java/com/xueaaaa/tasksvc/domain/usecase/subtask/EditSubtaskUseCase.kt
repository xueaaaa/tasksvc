package com.xueaaaa.tasksvc.domain.usecase.subtask

import com.xueaaaa.tasksvc.domain.model.subtask.Subtask
import com.xueaaaa.tasksvc.domain.repository.subtask.SubtaskRepository
import javax.inject.Inject

class EditSubtaskUseCase @Inject constructor(
    private val repo: SubtaskRepository
) {
    suspend fun edit(subtask: Subtask) {
        repo.update(subtask)
    }
}