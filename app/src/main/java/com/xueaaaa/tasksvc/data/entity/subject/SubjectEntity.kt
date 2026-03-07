package com.xueaaaa.tasksvc.data.entity.subject

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.xueaaaa.tasksvc.domain.model.subject.Subject
import com.xueaaaa.tasksvc.domain.model.weight.Weight
import java.util.UUID

@Entity(tableName = "subjects")
data class SubjectEntity(
    @PrimaryKey(autoGenerate = true) var id: Int? = null,
    val name: String,
    val weight: String,
    val teachers: List<String>
)

fun Subject.toSubjectEntity() : SubjectEntity {
    val entity = SubjectEntity(
        name = this.name,
        weight = this.weight.name,
        teachers = this.teachers
    )
    if (this.id != null) entity.id = this.id

    return entity
}

fun SubjectEntity.toSubject() : Subject {
    return Subject(
        id = this.id,
        name = this.name,
        weight = Weight.valueOf(this.weight),
        teachers = this.teachers
    )
}