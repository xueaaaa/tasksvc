package com.xueaaaa.tasksvc.domain.usecase.subtask

import com.xueaaaa.tasksvc.R
import com.xueaaaa.tasksvc.domain.model.subtask.Subtask
import com.xueaaaa.tasksvc.domain.model.task.Task
import com.xueaaaa.tasksvc.domain.model.ui.UiException
import com.xueaaaa.tasksvc.domain.repository.subtask.SubtaskRepository
import java.time.LocalDateTime
import javax.inject.Inject

class AddSubtaskUseCase @Inject constructor(
    private val repo: SubtaskRepository
) {
    suspend fun invoke(task: Task?, title: String, deadlineDate: LocalDateTime) : Result<Subtask> {
        if (title.isEmpty()) return Result.failure(UiException(messageId = R.string.task_title_empty_field_error))
        if (task == null) return Result.failure(UiException(messageId = R.string.empty_task_error))
        if (deadlineDate <= LocalDateTime.now()) return Result.failure(UiException(messageId = R.string.invalid_date_time_error))

        val subtask = Subtask(
            taskId = task.id,
            title = title,
            creationDate = LocalDateTime.now(),
            deadlineDate = deadlineDate,
            completed = false,
            comments = listOf()
        )

        val id = repo.insert(subtask)
        return if (id > 0) Result.success(subtask.copy(id = id.toInt()))
        else Result.failure(UiException(R.string.insertion_error))
    }
}