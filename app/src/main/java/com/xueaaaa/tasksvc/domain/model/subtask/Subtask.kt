package com.xueaaaa.tasksvc.domain.model.subtask

import com.xueaaaa.tasksvc.domain.model.task.Task
import java.time.LocalDateTime
import java.time.ZoneId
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

fun Subtask.calculateDeadlineScale(): Float {
    val now = LocalDateTime.now().atZone(ZoneId.systemDefault()).toEpochSecond()
    val ddDate = deadlineDate.atZone(ZoneId.systemDefault()).toEpochSecond()
    val createdAt = creationDate.atZone(ZoneId.systemDefault()).toEpochSecond()
    val remain = ddDate - now

    return (1 - (remain / (ddDate - createdAt).toFloat())).coerceIn(0f, 1f)
}

fun Subtask.remainingEpochSeconds() : Long {
    val now = LocalDateTime.now().atZone(ZoneId.systemDefault()).toEpochSecond()
    val ddDate = deadlineDate.atZone(ZoneId.systemDefault()).toEpochSecond()

    return ddDate - now
}