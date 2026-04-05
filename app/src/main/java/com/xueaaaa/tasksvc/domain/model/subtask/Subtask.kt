package com.xueaaaa.tasksvc.domain.model.subtask

import java.time.LocalDateTime
import java.util.UUID

data class Subtask(
    val id: Int = 0,
    val taskId: Int,
    val title: String,
    val creationDate: LocalDateTime,
    val deadlineDate: LocalDateTime,
    val completed: Boolean,
    val comments: List<String>
)
