package com.xueaaaa.tasksvc.domain.usecase.subject

import com.xueaaaa.tasksvc.domain.model.subject.Subject
import com.xueaaaa.tasksvc.domain.repository.subject.SubjectRepository
import javax.inject.Inject

class RemoveSubjectUseCase @Inject constructor(
    private val repo: SubjectRepository
) {
    suspend fun remove(subject: Subject) {
        repo.delete(subject)
    }
}