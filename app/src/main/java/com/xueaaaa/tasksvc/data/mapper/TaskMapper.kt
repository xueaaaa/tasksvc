package com.xueaaaa.tasksvc.data.mapper

import com.xueaaaa.tasksvc.data.entity.task.TaskEntity
import com.xueaaaa.tasksvc.data.entity.task.TaskWithDependencies
import com.xueaaaa.tasksvc.domain.model.task.Task

fun TaskWithDependencies.toTask() : Task {
    return Task(
        id = task.id,
        title = task.title,
        subject = subject.toSubject(),
        creationDate = task.creationDate,
        deadlineDate = task.deadlineDate,
        weight = task.weight,
        subtasks = subtasks.map { it.toSubtask() },
        completed = task.completed,
        comments = task.comments
    )
}

fun Task.toTaskEntity() : TaskEntity {
    return TaskEntity(
        id = id,
        title = title,
        subjectId = subject.id,
        creationDate = creationDate,
        deadlineDate = deadlineDate,
        weight = weight,
        completed = completed,
        comments = comments
    )
}