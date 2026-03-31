package com.xueaaaa.tasksvc.domain.usecase.task

import com.xueaaaa.tasksvc.R
import com.xueaaaa.tasksvc.domain.model.subject.Subject
import com.xueaaaa.tasksvc.domain.model.task.Task
import com.xueaaaa.tasksvc.domain.model.ui.UiException
import com.xueaaaa.tasksvc.domain.model.weight.Weight
import com.xueaaaa.tasksvc.domain.repository.task.TaskRepository
import java.time.LocalDateTime
import javax.inject.Inject

class AddTaskUseCase @Inject constructor(
    private val repo: TaskRepository
) {
    suspend fun invoke(title: String, subject: Subject?, deadlineDate: LocalDateTime, weight: Weight): Result<Long> {
        if (title.isEmpty()) return Result.failure(UiException(messageId = R.string.task_title_empty_field_error))
        if (subject == null) return Result.failure(UiException(messageId = R.string.empty_subject_error))
        if (deadlineDate <= LocalDateTime.now()) return Result.failure(UiException(messageId = R.string.invalid_date_time_error))

        val task = Task(
            title = title,
            subject = subject,
            creationDate = LocalDateTime.now(),
            deadlineDate = deadlineDate,
            weight = weight,
            subtasks = listOf(),
            completed = false,
            comments = listOf()
        )

        val id = repo.insert(task)
        return if (id > 0) Result.success(id)
        else Result.failure(UiException(R.string.insertion_error))
    }
}