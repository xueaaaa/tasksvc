package com.xueaaaa.tasksvc.data.entity.task

import androidx.room.Embedded
import androidx.room.Relation
import com.xueaaaa.tasksvc.data.entity.subject.SubjectEntity
import com.xueaaaa.tasksvc.data.entity.subtask.SubtaskEntity

data class TaskWithDependencies(
    @Embedded val task: TaskEntity,
    @Relation(
        parentColumn = "id",
        entityColumn = "taskId"
    )
    val subtasks: List<SubtaskEntity>,
    @Relation(
        parentColumn = "subjectId",
        entityColumn = "id",
        entity = SubjectEntity::class
    )
    val subject: SubjectEntity
)
