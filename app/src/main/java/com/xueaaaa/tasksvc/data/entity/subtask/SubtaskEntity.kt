package com.xueaaaa.tasksvc.data.entity.subtask

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.ForeignKey.Companion.CASCADE
import androidx.room.Index
import androidx.room.PrimaryKey
import com.xueaaaa.tasksvc.data.entity.task.TaskEntity
import java.time.LocalDateTime

@Entity(
    tableName = "subtasks",
    foreignKeys = [
        ForeignKey(
            entity = TaskEntity::class,
            parentColumns = ["id"],
            childColumns = ["taskId"],
            onDelete = CASCADE
        )
    ],
    indices = [ Index("taskId") ]
)
data class SubtaskEntity (
    @PrimaryKey(autoGenerate = true) var id: Int = 0,
    val taskId: Int,
    val title: String,
    val creationDate: LocalDateTime,
    val deadlineDate: LocalDateTime,
    val completed: Boolean,
    val comments: List<String>
)