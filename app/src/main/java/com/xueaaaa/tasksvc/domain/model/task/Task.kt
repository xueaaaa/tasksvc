package com.xueaaaa.tasksvc.domain.model.task

import com.xueaaaa.tasksvc.domain.model.subject.Subject
import com.xueaaaa.tasksvc.domain.model.subtask.Subtask
import com.xueaaaa.tasksvc.domain.model.weight.Weight
import java.time.LocalDateTime
import java.util.UUID

data class Task(
    val id: Int? = null,
    val title: String,
    val subject: Subject,
    val deadlineDate: LocalDateTime,
    val weight: Weight,
    val subtasks: List<Subtask>,
    val completed: Boolean,
    val comments: List<String>
)
