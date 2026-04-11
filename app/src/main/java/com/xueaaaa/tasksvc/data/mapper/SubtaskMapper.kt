package com.xueaaaa.tasksvc.data.mapper

import com.xueaaaa.tasksvc.data.entity.subtask.SubtaskEntity
import com.xueaaaa.tasksvc.domain.model.subtask.Subtask

fun Subtask.toSubtaskEntity() : SubtaskEntity {
    return SubtaskEntity(
        id = id,
        taskId = taskId,
        title = title,
        creationDate = creationDate,
        deadlineDate = deadlineDate,
        completed = completed,
        comments = comments
    )
}

fun SubtaskEntity.toSubtask() : Subtask {
    return Subtask(
        id = id,
        taskId = taskId,
        title = title,
        creationDate = creationDate,
        deadlineDate = deadlineDate,
        completed = completed,
        comments = comments
    )
}