package com.xueaaaa.tasksvc.data.entity.task

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey
import com.xueaaaa.tasksvc.data.entity.subject.SubjectEntity
import com.xueaaaa.tasksvc.domain.model.weight.Weight
import java.time.LocalDateTime

@Entity(
    tableName = "tasks",
    foreignKeys = [
        ForeignKey(
            entity = SubjectEntity::class,
            parentColumns = ["id"],
            childColumns = ["subjectId"]
        )
    ]
)
data class TaskEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val subjectId: Int,
    val creationDate: LocalDateTime,
    val deadlineDate: LocalDateTime,
    val weight: Weight,
    val completed: Boolean,
    val comments: List<String>
)
