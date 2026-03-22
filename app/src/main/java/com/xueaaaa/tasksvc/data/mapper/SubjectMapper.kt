package com.xueaaaa.tasksvc.data.mapper

import com.xueaaaa.tasksvc.data.entity.subject.SubjectEntity
import com.xueaaaa.tasksvc.domain.model.subject.Subject

fun Subject.toSubjectEntity() : SubjectEntity {
    return SubjectEntity(
        id = this.id,
        name = this.name,
        weight = this.weight,
        teachers = this.teachers
    )
}

fun SubjectEntity.toSubject() : Subject {
    return Subject(
        id = this.id,
        name = this.name,
        weight = this.weight,
        teachers = this.teachers
    )
}