package com.xueaaaa.tasksvc.domain.model.task

import com.xueaaaa.tasksvc.domain.model.subject.Subject
import com.xueaaaa.tasksvc.domain.model.subtask.Subtask
import com.xueaaaa.tasksvc.domain.model.weight.Weight
import java.time.LocalDateTime
import java.time.ZoneId

data class Task(
    val id: Int = 0,
    val title: String,
    val subject: Subject,
    val creationDate: LocalDateTime,
    val deadlineDate: LocalDateTime,
    val weight: Weight,
    val subtasks: List<Subtask>,
    val completed: Boolean,
    val comments: List<String>
)

fun Task.calculateDeadlineScale(): Float {
    val now = LocalDateTime.now().atZone(ZoneId.systemDefault()).toEpochSecond()
    val ddDate = deadlineDate.atZone(ZoneId.systemDefault()).toEpochSecond()
    val createdAt = creationDate.atZone(ZoneId.systemDefault()).toEpochSecond()
    val remain = ddDate - now

    return (1 - (remain / (ddDate - createdAt).toFloat())).coerceIn(0f, 1f)
}

fun Task.remainingEpochSeconds() : Long {
    val now = LocalDateTime.now().atZone(ZoneId.systemDefault()).toEpochSecond()
    val ddDate = deadlineDate.atZone(ZoneId.systemDefault()).toEpochSecond()

    return ddDate - now
}