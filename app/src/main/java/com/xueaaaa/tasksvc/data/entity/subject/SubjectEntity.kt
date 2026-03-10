package com.xueaaaa.tasksvc.data.entity.subject

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.xueaaaa.tasksvc.domain.model.subject.Subject
import com.xueaaaa.tasksvc.domain.model.weight.Weight
import java.util.UUID

@Entity(tableName = "subjects")
data class SubjectEntity(
    @PrimaryKey(autoGenerate = true) var id: Int = 0,
    val name: String,
    val weight: Weight,
    val teachers: List<String>
)